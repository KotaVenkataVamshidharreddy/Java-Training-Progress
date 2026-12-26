package com.practice.banking.dto;

import com.practice.banking.entity.BankTransaction;
import com.practice.banking.enums.TransactionStatus;
import com.practice.banking.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BankTransactionView(
    Long id,
    String transactionReference,
    String sourceAccount,
    String destinationAccount,
    BigDecimal amount,
    TransactionType transactionType,
    TransactionStatus transactionStatus,
    LocalDateTime transactionDate,
    String description) {
  public static BankTransactionView from(BankTransaction row) {
    return new BankTransactionView(
        row.getId(),
        row.getTransactionReference(),
        row.getSourceAccount() == null ? null : row.getSourceAccount().getAccountNumber(),
        row.getDestinationAccount() == null ? null : row.getDestinationAccount().getAccountNumber(),
        row.getAmount(),
        row.getTransactionType(),
        row.getTransactionStatus(),
        row.getTransactionDate(),
        row.getDescription());
  }
}
