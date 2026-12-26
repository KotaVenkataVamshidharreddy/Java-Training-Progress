package com.practice.studentbatch.batch.listener;

import com.practice.studentbatch.dto.StudentLine;
import com.practice.studentbatch.entity.StudentResult;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.listener.SkipListener;
import org.springframework.batch.infrastructure.item.file.FlatFileParseException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@StepScope
public class RejectListener implements SkipListener<StudentLine, StudentResult> {
  private final JdbcTemplate jdbc;
  private final String id;

  public RejectListener(JdbcTemplate jdbc, @Value("#{jobParameters['importId']}") String id) {
    this.jdbc = jdbc;
    this.id = id;
  }

  private void reject(Long student, int number, String raw, String reason) {
    jdbc.update(
        "insert into"
            + " rejected_records(import_id,student_id,line_number,raw_data,rejection_reason,rejected_at)"
            + " values(?,?,?,?,?,now())",
        id,
        student,
        number,
        raw,
        reason);
  }

  @Override
  public void onSkipInRead(Throwable t) {
    var e = (FlatFileParseException) t;
    reject(null, e.getLineNumber(), e.getInput(), "Malformed CSV: expected five fields");
  }

  @Override
  public void onSkipInProcess(StudentLine line, Throwable t) {
    reject(line.studentId(), line.line(), line.raw(), t.getMessage());
  }

  @Override
  public void onSkipInWrite(StudentResult row, Throwable t) {
    throw new IllegalStateException("Database writes must succeed or roll back", t);
  }
}
