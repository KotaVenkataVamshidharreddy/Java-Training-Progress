package com.practice.banking;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.practice.banking.enums.AccountType;
import com.practice.banking.exception.AccountNotFoundException;
import com.practice.banking.exception.MinimumBalanceException;
import com.practice.banking.repository.Accounts;
import com.practice.banking.service.AccountPolicy;
import com.practice.banking.service.BankService;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PolicyTest {
  @Test
  void minimum() {
    assertDoesNotThrow(
        () -> AccountPolicy.forType(AccountType.SAVINGS).check(BigDecimal.valueOf(500)));
    assertThrows(
        MinimumBalanceException.class,
        () -> AccountPolicy.forType(AccountType.CURRENT).check(BigDecimal.valueOf(999)));
  }

  @Test
  void missing() {
    Accounts accounts = mock(Accounts.class);
    assertThrows(
        AccountNotFoundException.class,
        () -> new BankService(accounts, null, null, null).get("unknown"));
  }
}
