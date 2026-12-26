package com.practice.studentbatch.batch.processor;

import com.practice.studentbatch.dto.StudentLine;
import com.practice.studentbatch.entity.StudentResult;
import com.practice.studentbatch.enums.ResultStatus;
import com.practice.studentbatch.exception.DuplicateStudentException;
import com.practice.studentbatch.exception.InvalidMarksException;
import com.practice.studentbatch.exception.InvalidStudentException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Component
@StepScope
public class GradeProcessor implements ItemProcessor<StudentLine, StudentResult> {
  private final String importId;
  private final JdbcTemplate jdbc;
  private final Set<Long> pending = new HashSet<>();

  public GradeProcessor(@Value("#{jobParameters['importId']}") String importId, JdbcTemplate jdbc) {
    this.importId = importId;
    this.jdbc = jdbc;
  }

  private int mark(String field) {
    try {
      int value = Integer.parseInt(field.trim());
      if (value < 0 || value > 100) throw new InvalidMarksException("Marks outside 0 to 100");
      return value;
    } catch (NumberFormatException e) {
      throw new InvalidMarksException("Expected numeric marks");
    }
  }

  public static String grade(int total) {
    if (total >= 270) return "A+";
    if (total >= 240) return "A";
    if (total >= 210) return "B";
    if (total >= 180) return "C";
    if (total >= 150) return "D";
    return "E";
  }

  @Override
  public StudentResult process(StudentLine line) {
    Long id = line.studentId();
    String[] fields = line.fields();
    String name = fields[1].trim();
    if (id == null || id <= 0 || name.isBlank() || name.length() > 255)
      throw new InvalidStudentException("Check ID and name");
    int m = mark(fields[2]), p = mark(fields[3]), c = mark(fields[4]);
    // Database covers committed chunks. Pending IDs cover this chunk until commit or rollback.
    if (pending.contains(id)
        || jdbc.queryForObject(
                "select count(*) from student_results where import_id=? and student_id=?",
                Integer.class,
                importId,
                id)
            > 0) throw new DuplicateStudentException("Duplicate student ID");
    if (TransactionSynchronizationManager.isSynchronizationActive()) {
      pending.add(id);
      TransactionSynchronizationManager.registerSynchronization(
          new TransactionSynchronization() {
            @Override
            public void afterCompletion(int status) {
              pending.remove(id);
            }
          });
    }
    int total = m + p + c;
    boolean pass = Math.min(m, Math.min(p, c)) >= 35;
    var r = new StudentResult();
    r.setImportId(importId);
    r.setStudentId(id);
    r.setStudentName(name);
    r.setMaths(m);
    r.setPhysics(p);
    r.setChemistry(c);
    r.setTotalMarks(total);
    r.setPercentage(
        BigDecimal.valueOf(total).divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP));
    r.setGrade(pass ? grade(total) : "F");
    r.setResultStatus(pass ? ResultStatus.PASS : ResultStatus.FAIL);
    r.setProcessedAt(LocalDateTime.now());
    return r;
  }
}
