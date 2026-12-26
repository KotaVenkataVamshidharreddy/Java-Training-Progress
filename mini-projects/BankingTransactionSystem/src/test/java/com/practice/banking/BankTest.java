package com.practice.banking;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.practice.banking.enums.AccountType;
import com.practice.banking.exception.InactiveAccountException;
import com.practice.banking.exception.InsufficientBalanceException;
import com.practice.banking.exception.InvalidAmountException;
import com.practice.banking.exception.MinimumBalanceException;
import com.practice.banking.exception.SameAccountTransferException;
import com.practice.banking.repository.Accounts;
import com.practice.banking.repository.Audits;
import com.practice.banking.repository.History;
import com.practice.banking.service.BankService;
import java.math.BigDecimal;
import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.boot.test.context.SpringBootTest
@org.springframework.test.context.ActiveProfiles("test")
@org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable(named = "TEST_USER", matches = ".+")
class BankTest {
  @Autowired BankService bank;
  @Autowired Accounts accounts;
  @Autowired History history;
  @Autowired Audits audits;

  @BeforeEach
  void prepare() {
    history.deleteAll();
    audits.deleteAll();
    accounts.deleteAll();
    seed("ACC1001", 10000);
    seed("ACC1002", 5000);
  }

  void seed(String number, int initial) {
    var a = bank.create("Demo", AccountType.SAVINGS, BigDecimal.valueOf(initial));
    a.setAccountNumber(number);
    accounts.save(a);
  }

  void balances(int a, int b) {
    assertEquals(a, bank.get("ACC1001").getBalance().intValueExact());
    assertEquals(b, bank.get("ACC1002").getBalance().intValueExact());
  }

  @Test
  void operations() {
    balances(10000, 5000);
    bank.deposit("ACC1001", BigDecimal.TEN);
    balances(10010, 5000);
    bank.withdraw("ACC1001", BigDecimal.TEN);
    bank.transfer("ACC1001", "ACC1002", BigDecimal.valueOf(2000));
    balances(8000, 7000);
    assertEquals(3, history.count());
  }

  @Test
  void rejected() {
    assertThrows(InvalidAmountException.class, () -> bank.deposit("ACC1001", BigDecimal.ZERO));
    assertThrows(
        SameAccountTransferException.class,
        () -> bank.transfer("ACC1001", "ACC1001", BigDecimal.ONE));
    assertThrows(
        MinimumBalanceException.class, () -> bank.withdraw("ACC1001", BigDecimal.valueOf(9900)));
    assertThrows(
        InsufficientBalanceException.class,
        () -> bank.withdraw("ACC1001", BigDecimal.valueOf(11000)));
    bank.deactivate("ACC1001");
    assertThrows(InactiveAccountException.class, () -> bank.deposit("ACC1001", BigDecimal.ONE));
    balances(10000, 5000);
    assertEquals(5, audits.count());
  }

  @Test
  void rollback() {
    assertThrows(java.io.IOException.class, bank::demonstrateRollback);
    balances(10000, 5000);
    assertEquals(0, history.count());
    assertEquals(1, audits.count());
  }

  @Test
  void concurrent() throws Exception {
    var pool = Executors.newFixedThreadPool(2);
    var start = new CyclicBarrier(2);
    Callable<Integer> request =
        () -> {
          start.await(10, TimeUnit.SECONDS);
          try {
            bank.withdraw("ACC1001", BigDecimal.valueOf(7000));
            return 1;
          } catch (InsufficientBalanceException e) {
            return 0;
          }
        };
    try {
      var a = pool.submit(request);
      var b = pool.submit(request);
      assertEquals(1, a.get() + b.get());
      balances(3000, 5000);
    } finally {
      pool.shutdownNow();
    }
  }
}
