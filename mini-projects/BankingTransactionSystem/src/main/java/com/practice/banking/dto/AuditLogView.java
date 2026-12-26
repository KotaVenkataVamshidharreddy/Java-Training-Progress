package com.practice.banking.dto;

import com.practice.banking.entity.AuditLog;
import java.time.LocalDateTime;

public record AuditLogView(
    Long id,
    String transactionReference,
    String action,
    String message,
    String status,
    LocalDateTime createdAt) {
  public static AuditLogView from(AuditLog row) {
    return new AuditLogView(
        row.getId(),
        row.getTransactionReference(),
        row.getAction(),
        row.getMessage(),
        row.getStatus(),
        row.getCreatedAt());
  }
}
