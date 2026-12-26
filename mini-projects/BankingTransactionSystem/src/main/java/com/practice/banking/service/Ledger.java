package com.practice.banking.service;

import com.practice.banking.entity.Account;
import com.practice.banking.entity.BankTransaction;
import com.practice.banking.enums.TransactionStatus;
import com.practice.banking.enums.TransactionType;
import com.practice.banking.repository.History;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class Ledger {
  private final History history;

  @Transactional(propagation = Propagation.REQUIRED)
  public BankTransaction record(
      String ref, TransactionType type, Account from, Account to, BigDecimal amount) {
    var row = new BankTransaction();
    row.setSourceAccount(from);
    row.setDestinationAccount(to);
    row.setTransactionReference(ref);
    row.setTransactionType(type);
    row.setTransactionStatus(TransactionStatus.SUCCESS);
    row.setDescription(type + " completed");
    row.setAmount(amount);
    return history.saveAndFlush(row);
  }
}
