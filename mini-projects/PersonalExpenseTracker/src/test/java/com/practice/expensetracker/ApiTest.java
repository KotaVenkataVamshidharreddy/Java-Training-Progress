package com.practice.expensetracker;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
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

  @Autowired JdbcTemplate jdbc;

  @Test
  void sampleData() throws Exception {
    String sql = java.nio.file.Files.readString(java.nio.file.Path.of("sample.sql"));
    assertTrue(jdbc.queryForObject("select database()", String.class).endsWith("_test"));
    jdbc.execute(sql.substring(sql.indexOf("INSERT")).trim());
    assertEquals(15, get("/api/transactions").size());
    assertEquals(get("/api/reports/category-wise"), get("/api/reports/category-wise-jdbc"));
    jdbc.execute("delete from financial_transactions");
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

  @Test
  void crud() throws Exception {
    String url = "/api/transactions";
    String body =
"""
{"description":"Lunch","category":"FOOD","amount":200,"transactionType":"EXPENSE","transactionDate":"2026-01-01"}
""";
    String item = url + "/" + call("POST", url, body, 201).get("id").asLong();
    assertEquals(200, get(item).get("amount").asInt());
    call("PUT", item, body.replace("200", "300"), 200);
    assertEquals(300, get("/api/reports/monthly?year=2026&month=1").get("totalExpenses").asInt());
    assertEquals(get("/api/reports/category-wise"), get("/api/reports/category-wise-jdbc"));
    call("POST", url, body.replace("200", "-1"), 400);
    call("DELETE", item, "", 204);
    call("GET", item, "", 404);
  }
}
