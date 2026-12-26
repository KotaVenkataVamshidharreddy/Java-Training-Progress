package com.practice.banking.entity;

import com.practice.banking.enums.AccountStatus;
import com.practice.banking.enums.AccountType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "accounts")
public class Account {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true)
  private String accountNumber;

  private String accountHolderName;

  @Enumerated(EnumType.STRING)
  private AccountType accountType;

  @Column(precision = 19, scale = 2)
  private BigDecimal balance;

  @Enumerated(EnumType.STRING)
  private AccountStatus status;

  @org.hibernate.annotations.CreationTimestamp private LocalDateTime createdAt;
  @org.hibernate.annotations.UpdateTimestamp private LocalDateTime updatedAt;
}
