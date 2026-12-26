package com.practice.banking.service;

import com.practice.banking.entity.AuditLog;
import com.practice.banking.enums.TransactionType;
import com.practice.banking.repository.Audits;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@lombok.extern.slf4j.Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {
  private final Audits audits;

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void failure(String ref, TransactionType type, Exception error) {
    log.warn("Rejected {} reference {}", type, ref);
    var log = new AuditLog();
    log.setTransactionReference(ref);
    log.setAction(type.name());
    log.setStatus("FAILED");
    log.setMessage(
        error instanceof org.springframework.dao.DataAccessException
            ? "Database failure"
            : error.getClass().getSimpleName());
    audits.save(log);
  }
}
