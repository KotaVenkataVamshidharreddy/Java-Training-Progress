package com.practice.studentbatch.batch.listener;

import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.stereotype.Component;

@Component
@lombok.extern.slf4j.Slf4j
@RequiredArgsConstructor
public class Progress implements JobExecutionListener, StepExecutionListener {
  private final io.micrometer.core.instrument.MeterRegistry metrics;

  @Override
  public void beforeJob(JobExecution job) {
    log.info("Starting {} at {}", job.getId(), job.getStartTime());
  }

  @Override
  public void afterJob(JobExecution job) {
    log.info(
        "Finished {} at {} status {} duration {}",
        job.getId(),
        job.getEndTime(),
        job.getStatus(),
        Duration.between(job.getStartTime(), job.getEndTime()));
    metrics.counter("students.jobs", "status", job.getStatus().name()).increment();
  }

  @Override
  public ExitStatus afterStep(StepExecution step) {
    log.info(
        "{} read={} written={} skipped={} commits={} rollbacks={}",
        step.getStepName(),
        step.getReadCount(),
        step.getWriteCount(),
        step.getSkipCount(),
        step.getCommitCount(),
        step.getRollbackCount());
    if (step.getStepName().startsWith("process")) {
      metrics.counter("students.processed").increment(step.getWriteCount());
      metrics.counter("students.rejected").increment(step.getSkipCount());
    }
    return null;
  }
}
