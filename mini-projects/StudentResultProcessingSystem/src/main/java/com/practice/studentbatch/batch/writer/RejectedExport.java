package com.practice.studentbatch.batch.writer;

import com.practice.studentbatch.repository.Rejections;
import java.nio.file.Files;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RejectedExport implements StepExecutionListener {
  private final ExportFiles files;
  private final Rejections rejections;

  @Override
  public void beforeStep(StepExecution step) {
    String id = step.getJobExecution().getJobParameters().getString("importId");
    try (var file = Files.newBufferedWriter(files.path("rejected", "csv"))) {
      file.write("lineNumber,rawData,reason\n");
      for (var row : rejections.findByImportIdOrderByLineNumber(id)) {
        file.write(
            row.getLineNumber()
                + ","
                + Csv.quote(row.getRawData())
                + ","
                + Csv.quote(row.getRejectionReason())
                + "\n");
      }
    } catch (java.io.IOException e) {
      throw new java.io.UncheckedIOException(e);
    }
  }
}
