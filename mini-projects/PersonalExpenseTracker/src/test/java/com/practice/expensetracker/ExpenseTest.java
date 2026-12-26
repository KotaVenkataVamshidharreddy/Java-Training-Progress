package com.practice.expensetracker;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.practice.expensetracker.dto.Summary;
import com.practice.expensetracker.dto.TransactionRequest;
import com.practice.expensetracker.dto.TransactionView;
import com.practice.expensetracker.entity.Entry;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import com.practice.expensetracker.exception.InvalidTransactionException;
import com.practice.expensetracker.exception.TransactionNotFoundException;
import com.practice.expensetracker.repository.Entries;
import com.practice.expensetracker.service.TransactionService;
import com.practice.expensetracker.service.impl.TransactionServiceImpl;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ExpenseTest {
  Entries entries = mock(Entries.class);
  TransactionService service = new TransactionServiceImpl(event -> {}, entries, null);

  TransactionView add(int amount) {
    return service.add(
        new TransactionRequest(
            "Lunch",
            BigDecimal.valueOf(amount),
            TransactionType.EXPENSE,
            Category.FOOD,
            LocalDate.now()));
  }

  @Test
  void addValid() {
    when(entries.saveAndFlush(any())).thenAnswer(call -> call.getArgument(0));
    assertEquals(BigDecimal.TEN, add(10).amount());
  }

  @Test
  void updateThenDelete() {
    var row = row(200, TransactionType.EXPENSE);
    row.setId(1L);
    when(entries.findById(1L)).thenReturn(Optional.of(row));
    when(entries.saveAndFlush(row)).thenReturn(row);
    var result =
        service.update(
            1L,
            new TransactionRequest(
                "Dinner", BigDecimal.TEN, TransactionType.EXPENSE, Category.FOOD, LocalDate.now()));
    assertEquals("Dinner", result.description());
    assertEquals(BigDecimal.TEN, service.get(1L).amount());
    service.delete(1L);
    verify(entries).delete(row);
  }

  @Test
  void rankings() {
    when(entries.findByTransactionType(TransactionType.EXPENSE))
        .thenReturn(
            List.of(
                row(10, TransactionType.EXPENSE),
                row(12, TransactionType.EXPENSE),
                row(15, TransactionType.EXPENSE),
                row(1, TransactionType.EXPENSE)));
    assertEquals(3, service.top().size());
    assertEquals(service.max(), service.top().getFirst());
    assertEquals(BigDecimal.ONE, service.min().amount());
  }

  @Test
  void invalid() {
    assertThrows(InvalidTransactionException.class, () -> add(-1));
  }

  @Test
  void missing() {
    assertThrows(TransactionNotFoundException.class, () -> service.get(99L));
  }

  @Test
  void empty() {
    assertEquals(BigDecimal.ZERO, service.summary().remainingBalance());
  }

  Entry row(int amount, TransactionType type) {
    var e = new Entry();
    e.setTransactionType(type);
    e.setAmount(BigDecimal.valueOf(amount));
    e.setCategory(Category.FOOD);
    return e;
  }

  @Test
  void totals() {
    when(entries.findAll())
        .thenReturn(List.of(row(100, TransactionType.INCOME), row(10, TransactionType.EXPENSE)));
    assertEquals(
        new Summary(BigDecimal.valueOf(100), BigDecimal.TEN, BigDecimal.valueOf(90)),
        service.summary());
  }

  @Test
  void grouped() {
    when(entries.findByTransactionType(TransactionType.EXPENSE))
        .thenReturn(List.of(row(200, TransactionType.EXPENSE), row(300, TransactionType.EXPENSE)));
    assertEquals(BigDecimal.valueOf(500), service.categories().get(Category.FOOD));
  }
}
