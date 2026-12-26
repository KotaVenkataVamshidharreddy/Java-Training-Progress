package com.practice.studentbatch.batch.tasklet;

import com.practice.studentbatch.service.ResultReports;
import java.nio.file.Files;
import java.nio.file.Path;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@StepScope
@RequiredArgsConstructor
public class SummaryTask implements Tasklet {
  private final ResultReports reports;

  @Value("#{jobParameters['importId']}")
  private String id;

  @Value("${practice.output}")
  private String output;

  @Override
  public RepeatStatus execute(
      StepContribution contribution,
      org.springframework.batch.core.scope.context.ChunkContext context)
      throws Exception {
    var summary = reports.summary(id);
    Files.writeString(
        Path.of(output, "summary-" + id + ".txt"),
        summary.entrySet().stream()
            .map(e -> e.getKey() + " = " + e.getValue())
            .collect(java.util.stream.Collectors.joining("\n")));
    return RepeatStatus.FINISHED;
  }
}
