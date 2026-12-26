package com.practice.studentbatch.dto;

import com.practice.studentbatch.entity.RejectedRecord;
import java.time.LocalDateTime;

public record RejectedRecordView(
    Long id,
    String importId,
    Long studentId,
    Integer lineNumber,
    String rawData,
    String rejectionReason,
    LocalDateTime rejectedAt) {
  public static RejectedRecordView from(RejectedRecord row) {
    return new RejectedRecordView(
        row.getId(),
        row.getImportId(),
        row.getStudentId(),
        row.getLineNumber(),
        row.getRawData(),
        row.getRejectionReason(),
        row.getRejectedAt());
  }
}
