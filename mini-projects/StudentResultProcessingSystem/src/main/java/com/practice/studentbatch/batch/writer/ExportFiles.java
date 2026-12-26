package com.practice.studentbatch.batch.writer;

import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.batch.core.configuration.annotation.JobScope;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@JobScope
public class ExportFiles {
  @Value("${practice.output}")
  private String directory;

  @Value("#{jobParameters['importId']}")
  private String id;

  public Path path(String prefix, String extension) throws java.io.IOException {
    return Files.createDirectories(Path.of(directory)).resolve(prefix + "-" + id + "." + extension);
  }
}
