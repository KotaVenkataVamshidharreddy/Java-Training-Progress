package com.practice.studentbatch.dto;

import com.practice.studentbatch.entity.StudentResult;
import com.practice.studentbatch.enums.ResultStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StudentResultView(
    Long id,
    String importId,
    Long studentId,
    String studentName,
    Integer maths,
    Integer physics,
    Integer chemistry,
    Integer totalMarks,
    BigDecimal percentage,
    String grade,
    ResultStatus resultStatus,
    LocalDateTime processedAt) {
  public static StudentResultView from(StudentResult row) {
    return new StudentResultView(
        row.getId(),
        row.getImportId(),
        row.getStudentId(),
        row.getStudentName(),
        row.getMaths(),
        row.getPhysics(),
        row.getChemistry(),
        row.getTotalMarks(),
        row.getPercentage(),
        row.getGrade(),
        row.getResultStatus(),
        row.getProcessedAt());
  }
}
