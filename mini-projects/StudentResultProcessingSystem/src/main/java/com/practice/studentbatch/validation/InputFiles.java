package com.practice.studentbatch.validation;

import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class InputFiles {
  @Value("${practice.input}")
  private String directory;

  public Path resolve(String file) {
    if (file == null || !file.matches("[a-zA-Z0-9_-][a-zA-Z0-9_.-]*[.]csv"))
      throw new IllegalArgumentException("Supply a CSV filename only");
    try {
      var base = Path.of(directory).toRealPath();
      var path = base.resolve(file).toRealPath();
      if (path.getParent().equals(base) && Files.isRegularFile(path)) return path;
    } catch (java.io.IOException ignored) {
    }
    throw new IllegalArgumentException("CSV not found in input directory");
  }
}
