package com.practice.banking.repository;

import com.practice.banking.entity.Account;
import com.practice.banking.entity.BankTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface History extends JpaRepository<BankTransaction, Long> {
  List<BankTransaction> findBySourceAccountOrDestinationAccountOrderByTransactionDateDesc(
      Account source, Account destination);
}
