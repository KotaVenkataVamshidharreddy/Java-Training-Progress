package com.practice.banking.repository;

import com.practice.banking.entity.Account;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Accounts extends JpaRepository<Account, Long> {
  Optional<Account> findByAccountNumber(String number);

  @org.springframework.data.jpa.repository.Query(
      "select a.id from Account a where a.accountNumber=?1")
  Optional<Long> idFor(String number);

  @org.springframework.data.jpa.repository.Lock(LockModeType.PESSIMISTIC_WRITE)
  Optional<Account> findLockedById(Long id);
}
