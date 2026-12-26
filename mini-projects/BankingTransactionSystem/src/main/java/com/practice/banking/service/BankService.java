package com.practice.banking.service;

import com.practice.banking.entity.Account;
import com.practice.banking.entity.BankTransaction;
import com.practice.banking.enums.AccountStatus;
import com.practice.banking.enums.AccountType;
import com.practice.banking.enums.TransactionType;
import com.practice.banking.exception.AccountNotFoundException;
import com.practice.banking.exception.InactiveAccountException;
import com.practice.banking.exception.InvalidAmountException;
import com.practice.banking.exception.SameAccountTransferException;
import com.practice.banking.exception.TransactionFailedException;
import com.practice.banking.repository.Accounts;
import io.micrometer.core.instrument.MeterRegistry;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
@RequiredArgsConstructor
public class BankService {
  private final Accounts accounts;
  private final AuditService audit;
  private final Ledger ledger;
  private final MeterRegistry metrics;

  private AccountNotFoundException missing() {
    return new AccountNotFoundException("Unknown account");
  }

  public Account get(String number) {
    return accounts.findByAccountNumber(number).orElseThrow(this::missing);
  }

  private Long id(String number) {
    return accounts.idFor(number).orElseThrow(this::missing);
  }

  private Account lock(Long id) {
    return accounts.findLockedById(id).orElseThrow(this::missing);
  }

  private void validate(BigDecimal amount) {
    if (amount == null
        || amount.signum() <= 0
        || amount.scale() > 2
        || amount.precision() - amount.scale() > 17)
      throw new InvalidAmountException("Use a positive amount with at most two decimals");
  }

  @Transactional
  public Account create(String name, AccountType type, BigDecimal initial) {
    validate(initial);
    AccountPolicy.forType(type).check(initial);
    var a = new Account();
    a.setAccountNumber("ACC" + UUID.randomUUID());
    a.setAccountType(type);
    a.setAccountHolderName(name);
    a.setStatus(AccountStatus.ACTIVE);
    a.setBalance(initial);
    return accounts.save(a);
  }

  @Transactional
  public Account deactivate(String number) {
    var a = lock(id(number));
    a.setStatus(AccountStatus.INACTIVE);
    return a;
  }

  private void active(Account a) {
    if (a != null && a.getStatus() != AccountStatus.ACTIVE)
      throw new InactiveAccountException("Account inactive");
  }

  private void debit(Account a, BigDecimal amount) {
    var remaining = a.getBalance().subtract(amount);
    AccountPolicy.forType(a.getAccountType()).check(remaining);
    a.setBalance(remaining);
  }

  @Transactional
  public BankTransaction deposit(String to, BigDecimal amount) {
    return post(TransactionType.DEPOSIT, null, to, amount);
  }

  @Transactional
  public BankTransaction withdraw(String from, BigDecimal amount) {
    return post(TransactionType.WITHDRAWAL, from, null, amount);
  }

  @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
  public BankTransaction transfer(String from, String to, BigDecimal amount) {
    return post(TransactionType.TRANSFER, from, to, amount);
  }

  private BankTransaction post(TransactionType type, String from, String to, BigDecimal amount) {
    String ref = "TXN" + UUID.randomUUID();
    TransactionSynchronizationManager.registerSynchronization(
        new TransactionSynchronization() {
          @Override
          public void afterCompletion(int status) {
            if (status == STATUS_COMMITTED || status == STATUS_ROLLED_BACK)
              metrics
                  .counter(
                      "bank.operations",
                      "type",
                      type.name(),
                      "outcome",
                      status == STATUS_COMMITTED ? "success" : "failed")
                  .increment();
          }
        });
    try {
      validate(amount);
      // Resolve scalar IDs first so no stale entity enters the persistence context before locking.
      Long source = type == TransactionType.DEPOSIT ? null : id(from);
      Long destination = type == TransactionType.WITHDRAWAL ? null : id(to);
      if (Objects.equals(source, destination))
        throw new SameAccountTransferException("Choose two different accounts");
      Map<Long, Account> locked = new HashMap<>();
      java.util.stream.Stream.of(source, destination)
          .filter(Objects::nonNull)
          .sorted()
          .forEach(key -> locked.put(key, lock(key)));
      Account sender = locked.get(source), receiver = locked.get(destination);
      active(sender);
      active(receiver);
      if (sender != null) debit(sender, amount);
      if (receiver != null) receiver.setBalance(receiver.getBalance().add(amount));
      return ledger.record(ref, type, sender, receiver, amount);
    } catch (RuntimeException e) {
      audit.failure(ref, type, e);
      if (e instanceof org.springframework.dao.DataAccessException)
        throw new TransactionFailedException("Database operation failed");
      throw e;
    }
  }

  @Transactional(rollbackFor = Exception.class)
  public void demonstrateRollback() throws java.io.IOException {
    var sender = lock(id("ACC1001"));
    debit(sender, new BigDecimal("2000"));
    accounts.flush();
    var failure = new java.io.IOException("Stopped before crediting ACC1002");
    audit.failure("TXN" + UUID.randomUUID(), TransactionType.TRANSFER, failure);
    throw failure;
  }
}
