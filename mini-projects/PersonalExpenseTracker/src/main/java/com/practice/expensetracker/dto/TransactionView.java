package com.practice.expensetracker.dto;

import com.practice.expensetracker.entity.Entry;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TransactionView(
    Long id,
    String description,
    BigDecimal amount,
    TransactionType transactionType,
    Category category,
    LocalDate transactionDate,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {
  public static TransactionView from(Entry e) {
    return new TransactionView(
        e.getId(),
        e.getDescription(),
        e.getAmount(),
        e.getTransactionType(),
        e.getCategory(),
        e.getTransactionDate(),
        e.getCreatedAt(),
        e.getUpdatedAt());
  }
}
