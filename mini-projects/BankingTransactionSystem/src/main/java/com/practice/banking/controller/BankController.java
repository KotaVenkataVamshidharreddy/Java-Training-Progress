package com.practice.banking.controller;

import com.practice.banking.dto.AccountView;
import com.practice.banking.dto.AuditLogView;
import com.practice.banking.dto.BankTransactionView;
import com.practice.banking.entity.BankTransaction;
import com.practice.banking.enums.AccountType;
import com.practice.banking.enums.TransactionStatus;
import com.practice.banking.enums.TransactionType;
import com.practice.banking.repository.Accounts;
import com.practice.banking.repository.Audits;
import com.practice.banking.repository.History;
import com.practice.banking.service.BankService;
import com.practice.banking.service.Reports;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BankController {
  private final BankService bank;
  private final Accounts accounts;
  private final Audits audits;
  private final Reports reports;
  private final History history;

  record Opening(
      @NotBlank @Size(max = 255) String accountHolderName,
      @NotNull AccountType accountType,
      @NotNull @Positive BigDecimal initialBalance) {}

  record Payment(@NotBlank String accountNumber, @NotNull @Positive BigDecimal amount) {}

  record Transfer(
      @NotBlank String sourceAccountNumber,
      @NotBlank String destinationAccountNumber,
      @NotNull @Positive BigDecimal amount) {}

  record Receipt(
      String transactionReference, String message, BigDecimal amount, TransactionStatus status) {}

  private Receipt receipt(BankTransaction t) {
    return new Receipt(
        t.getTransactionReference(),
        t.getTransactionType() == TransactionType.TRANSFER
            ? "Money transferred successfully"
            : t.getDescription(),
        t.getAmount(),
        t.getTransactionStatus());
  }

  @PostMapping("/accounts")
  @ResponseStatus(HttpStatus.CREATED)
  public AccountView create(@Valid @RequestBody Opening r) {
    return AccountView.from(
        bank.create(r.accountHolderName(), r.accountType(), r.initialBalance()));
  }

  @GetMapping("/accounts")
  public List<AccountView> all() {
    return accounts.findAll().stream().map(AccountView::from).toList();
  }

  @GetMapping("/accounts/{number}")
  public AccountView get(@PathVariable String number) {
    return AccountView.from(bank.get(number));
  }

  @GetMapping("/accounts/{number}/balance")
  public BigDecimal balance(@PathVariable String number) {
    return bank.get(number).getBalance();
  }

  @PatchMapping("/accounts/{number}/deactivate")
  public AccountView deactivate(@PathVariable String number) {
    return AccountView.from(bank.deactivate(number));
  }

  @PostMapping("/transactions/deposit")
  public Receipt deposit(@Valid @RequestBody Payment r) {
    return receipt(bank.deposit(r.accountNumber(), r.amount()));
  }

  @PostMapping("/transactions/withdraw")
  public Receipt withdraw(@Valid @RequestBody Payment r) {
    return receipt(bank.withdraw(r.accountNumber(), r.amount()));
  }

  @PostMapping("/transactions/transfer")
  public Receipt transfer(@Valid @RequestBody Transfer r) {
    return receipt(
        bank.transfer(r.sourceAccountNumber(), r.destinationAccountNumber(), r.amount()));
  }

  @GetMapping("/transactions/history/{number}")
  public List<BankTransactionView> history(@PathVariable String number) {
    var account = bank.get(number);
    return history
        .findBySourceAccountOrDestinationAccountOrderByTransactionDateDesc(account, account)
        .stream()
        .map(BankTransactionView::from)
        .toList();
  }

  @GetMapping("/reports/statement/{number}")
  public Map<String, Object> statement(
      @PathVariable String number,
      @RequestParam(defaultValue = "1900-01-01") LocalDate startDate,
      @RequestParam(defaultValue = "9999-12-30") LocalDate endDate) {
    return reports.statement(bank.get(number).getId(), startDate, endDate);
  }

  @GetMapping("/reports/daily")
  public List<Map<String, Object>> daily(@RequestParam LocalDate date) {
    return reports.daily(date);
  }

  @GetMapping("/audit-logs")
  public List<AuditLogView> logs() {
    return audits.findAll().stream().map(AuditLogView::from).toList();
  }
}
