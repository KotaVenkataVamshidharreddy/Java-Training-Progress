package com.practice.banking.service;

import com.practice.banking.entity.BankTransaction;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepositExample {
  private final org.springframework.transaction.support.TransactionTemplate template;
  private final BankService bank;

  public BankTransaction deposit(String number, BigDecimal amount) {
    return template.execute(status -> bank.deposit(number, amount));
  }
}
