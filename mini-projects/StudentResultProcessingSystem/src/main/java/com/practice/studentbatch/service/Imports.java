package com.practice.studentbatch.service;

import com.practice.studentbatch.dto.ImportRequest;
import com.practice.studentbatch.exception.ImportNotFoundException;
import com.practice.studentbatch.validation.InputFiles;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.support.TaskExecutorJobOperator;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.stereotype.Service;

@Service
public class Imports {
  private final Job job;
  private final JobRepository repository;
  private final InputFiles files;
  private final ResultReports reports;
  private final TaskExecutorJobOperator operator;

  public Imports(
      Job job,
      JobRepository repository,
      InputFiles files,
      ResultReports reports,
      org.springframework.batch.core.configuration.JobRegistry registry)
      throws Exception {
    this.job = job;
    this.repository = repository;
    this.files = files;
    this.reports = reports;
    operator = new TaskExecutorJobOperator();
    operator.setJobRepository(repository);
    operator.setJobRegistry(registry);
    operator.setTaskExecutor(
        new org.springframework.core.task.VirtualThreadTaskExecutor("import-"));
    operator.afterPropertiesSet();
  }

  private JobExecution execution(long id) {
    return Optional.ofNullable(repository.getJobExecution(id))
        .orElseThrow(() -> new ImportNotFoundException("Unknown execution"));
  }

  private Map<String, Object> submitted(JobExecution run) {
    return Map.of(
        "jobName",
        job.getName(),
        "executionId",
        run.getId(),
        "status",
        run.getStatus(),
        "message",
        "Batch job submitted successfully");
  }

  public synchronized Map<String, Object> start(ImportRequest request) throws Exception {
    files.resolve(request.inputFile());
    var parameters =
        new JobParametersBuilder()
            .addString("importId", request.importId())
            .addString("inputFile", request.inputFile(), false)
            .toJobParameters();
    if (repository.getJobInstance(job.getName(), parameters) != null)
      throw new IllegalArgumentException(
          "Import ID already used. Restart a failed execution or choose a new ID.");
    return submitted(operator.start(job, parameters));
  }

  // Reusing the saved parameters keeps the same job instance and checkpoint.
  public synchronized Map<String, Object> restart(long id) throws Exception {
    var previous = execution(id);
    if (previous.getStatus() != BatchStatus.FAILED
        || repository.getLastJobExecution(previous.getJobInstance()).getId() != id)
      throw new IllegalArgumentException("Restart only the latest failed execution");
    files.resolve(previous.getJobParameters().getString("inputFile"));
    return submitted(operator.start(job, previous.getJobParameters()));
  }

  private Map<String, Object> describe(JobExecution e) {
    return Map.of(
        "executionId",
        e.getId(),
        "status",
        e.getStatus(),
        "importId",
        e.getJobParameters().getString("importId"));
  }

  public Map<String, Object> status(long id) {
    var run = execution(id);
    var data = reports.summary(run.getJobParameters().getString("importId"));
    data.putAll(describe(run));
    return data;
  }

  public List<Map<String, Object>> history() {
    return repository.getJobInstances(job.getName(), 0, 100).stream()
        .flatMap(i -> repository.getJobExecutions(i).stream())
        .sorted(Comparator.comparingLong(JobExecution::getId).reversed())
        .map(this::describe)
        .toList();
  }
}
