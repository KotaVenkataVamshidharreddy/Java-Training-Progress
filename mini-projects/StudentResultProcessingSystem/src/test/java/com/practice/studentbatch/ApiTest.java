package com.practice.studentbatch;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.practice.studentbatch.entity.StudentResult;
import com.practice.studentbatch.repository.Results;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@org.springframework.boot.test.context.SpringBootTest(
    webEnvironment =
        org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT)
@org.springframework.test.context.ActiveProfiles("test")
@org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable(named = "TEST_USER", matches = ".+")
class ApiTest {
  @org.springframework.beans.factory.annotation.Value("${local.server.port}")
  int port;

  HttpClient client = HttpClient.newHttpClient();

  JsonNode call(String method, String url, String body, int expected) throws Exception {
    var request =
        HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + url))
            .header("Content-Type", "application/json")
            .method(method, HttpRequest.BodyPublishers.ofString(body))
            .build();
    var response = client.send(request, HttpResponse.BodyHandlers.ofString());
    assertEquals(expected, response.statusCode(), response.body());
    return new JsonMapper().readTree(response.body());
  }

  JsonNode get(String url) throws Exception {
    return call("GET", url, "", 200);
  }

  @Test
  void monitoring() throws Exception {
    assertEquals("UP", get("/actuator/health").get("status").asString());
    assertTrue(get("/actuator/info").has("app"));
    assertTrue(get("/actuator/metrics").has("names"));
    assertTrue(
        client
            .send(
                HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/")).build(),
                HttpResponse.BodyHandlers.ofString())
            .body()
            .contains("<form"));
  }

  @org.springframework.test.context.bean.override.mockito.MockitoSpyBean
  JdbcBatchItemWriter<StudentResult> writer;

  @Autowired Results results;

  String id() {
    return "T" + UUID.randomUUID().toString().toUpperCase(Locale.ROOT);
  }

  String request(String id, String file) {
    return "{\"importId\":\"" + id + "\",\"inputFile\":\"" + file + "\"}";
  }

  long start(String id, String file) throws Exception {
    return call("POST", "/api/batch/start", request(id, file), 202).get("executionId").asLong();
  }

  JsonNode await(long execution, String expected) throws Exception {
    for (int attempt = 0; attempt < 150; attempt++) {
      Thread.sleep(150);
      var status = get("/api/batch/status/" + execution);
      if (!status.get("status").asString().startsWith("START")) {
        assertEquals(expected, status.get("status").asString(), status.toString());
        return status;
      }
    }
    throw new AssertionError("Execution timeout");
  }

  @Test
  void sample() throws Exception {
    var id = id();
    var data = await(start(id, "students.csv"), "COMPLETED");
    assertEquals(8, data.get("totalRecords").asInt());
    assertEquals(6, data.get("processedRecords").asInt());
    assertEquals(5, data.get("passedStudents").asInt());
    assertEquals(1, data.get("failedStudents").asInt());
    assertEquals(2, data.get("rejectedRecords").asInt());
    assertEquals(6, get("/api/results?importId=" + id).size());
    assertEquals(2, get("/api/reports/rejected?importId=" + id).size());
    assertEquals(
        7, Files.readAllLines(Path.of("target/test-output/student-results-" + id + ".csv")).size());
    assertEquals(
        3, Files.readAllLines(Path.of("target/test-output/rejected-" + id + ".csv")).size());
    assertTrue(
        Files.readString(Path.of("target/test-output/summary-" + id + ".txt"))
            .contains("passedStudents = 5"));
    call("POST", "/api/batch/start", request(id, "students.csv"), 400);
    call("POST", "/api/batch/start", request(id(), "../students.csv"), 400);
    assertTrue(get("/api/batch/history").isArray());
  }

  @Test
  void duplicatesAndMalformedRows() throws Exception {
    String id = id();
    var data = await(start(id, "validation.csv"), "COMPLETED");
    assertEquals(5, data.get("rejectedRecords").asInt());
    assertEquals(2, data.get("processedRecords").asInt());
  }

  @Test
  void retryTransient() throws Exception {
    doThrow(new org.springframework.dao.TransientDataAccessResourceException("Temporary outage"))
        .doCallRealMethod()
        .when(writer)
        .write(any());
    await(start(id(), "students.csv"), "COMPLETED");
    verify(writer, times(3)).write(any());
  }

  @Test
  void rollbackAndRestart() throws Exception {
    String id = id();
    var calls = new java.util.concurrent.atomic.AtomicInteger();
    doAnswer(
            invocation -> {
              invocation.callRealMethod();
              if (calls.incrementAndGet() == 3)
                throw new IllegalStateException("Fail after chunk three writes");
              return null;
            })
        .when(writer)
        .write(any());
    long execution = start(id, "large.csv");
    await(execution, "FAILED");
    assertEquals(10, results.findByImportId(id).size());
    long next =
        call("POST", "/api/batch/restart/" + execution, "", 202).get("executionId").asLong();
    await(next, "COMPLETED");
    assertEquals(50, results.findByImportId(id).size());
    assertEquals(11, calls.get());
  }
}
