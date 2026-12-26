package com.practice.banking.service;

import com.practice.banking.enums.AccountType;
import com.practice.banking.exception.InsufficientBalanceException;
import com.practice.banking.exception.MinimumBalanceException;
import java.math.BigDecimal;

public interface AccountPolicy {
  BigDecimal minimum();

  default void check(BigDecimal balance) {
    if (balance.signum() < 0) throw new InsufficientBalanceException("Insufficient funds");
    if (balance.compareTo(minimum()) < 0)
      throw new MinimumBalanceException("Keep at least " + minimum());
  }

  static AccountPolicy forType(AccountType type) {
    return switch (type) {
      case SAVINGS -> new SavingsAccountPolicy();
      case CURRENT -> new CurrentAccountPolicy();
    };
  }
}

class SavingsAccountPolicy implements AccountPolicy {
  @Override
  public BigDecimal minimum() {
    return BigDecimal.valueOf(500);
  }
}

class CurrentAccountPolicy implements AccountPolicy {
  @Override
  public BigDecimal minimum() {
    return BigDecimal.valueOf(1000);
  }
}
