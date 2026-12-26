package com.practice.banking.dto;

import com.practice.banking.entity.Account;
import com.practice.banking.enums.AccountStatus;
import com.practice.banking.enums.AccountType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountView(
    Long id,
    String accountNumber,
    String accountHolderName,
    AccountType accountType,
    BigDecimal balance,
    AccountStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {
  public static AccountView from(Account row) {
    return new AccountView(
        row.getId(),
        row.getAccountNumber(),
        row.getAccountHolderName(),
        row.getAccountType(),
        row.getBalance(),
        row.getStatus(),
        row.getCreatedAt(),
        row.getUpdatedAt());
  }
}
