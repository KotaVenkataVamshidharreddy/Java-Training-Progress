package com.practice.banking.repository;

import com.practice.banking.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Audits extends JpaRepository<AuditLog, Long> {}
