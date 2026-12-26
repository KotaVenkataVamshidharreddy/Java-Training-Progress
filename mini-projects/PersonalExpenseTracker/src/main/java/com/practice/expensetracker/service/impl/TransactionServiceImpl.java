package com.practice.expensetracker.service.impl;

import static java.util.stream.Collectors.*;

import com.practice.expensetracker.dto.Summary;
import com.practice.expensetracker.dto.TransactionRequest;
import com.practice.expensetracker.dto.TransactionView;
import com.practice.expensetracker.entity.Entry;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import com.practice.expensetracker.exception.InvalidTransactionException;
import com.practice.expensetracker.exception.TransactionNotFoundException;
import com.practice.expensetracker.repository.Entries;
import com.practice.expensetracker.repository.jdbc.Reports;
import com.practice.expensetracker.service.TransactionService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
  private final org.springframework.context.ApplicationEventPublisher events;
  private final Entries entries;
  private final Reports reports;
  private static final Comparator<Entry> byAmount = Comparator.comparing(Entry::getAmount);

  private Entry find(Long id) {
    return entries
        .findById(id)
        .orElseThrow(() -> new TransactionNotFoundException("Unknown transaction " + id));
  }

  private TransactionView save(Entry e, TransactionRequest r) {
    if (r.amount() == null || r.amount().signum() <= 0)
      throw new InvalidTransactionException("Amount must be positive");
    e.setDescription(r.description());
    e.setAmount(r.amount());
    e.setCategory(r.category());
    e.setTransactionType(r.transactionType());
    e.setTransactionDate(r.transactionDate());
    return TransactionView.from(entries.saveAndFlush(e));
  }

  private List<Entry> expenses() {
    return entries.findByTransactionType(TransactionType.EXPENSE);
  }

  private List<TransactionView> views(List<Entry> rows) {
    return rows.stream().map(TransactionView::from).toList();
  }

  private BigDecimal sum(
      List<Entry> rows,
      TransactionType type) { // Keep one type, extract amounts and fold them into a single total.
    return rows.stream()
        .filter(e -> e.getTransactionType() == type)
        .map(Entry::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  @Override
  @Transactional
  public TransactionView add(TransactionRequest request) {
    var created = save(new Entry(), request);
    events.publishEvent(created);
    return created;
  }

  @Override
  @Transactional
  public TransactionView update(Long id, TransactionRequest request) {
    return save(find(id), request);
  }

  @Override
  @Transactional
  public void delete(Long id) {
    entries.delete(find(id));
  }

  @Override
  public TransactionView get(Long id) {
    return TransactionView.from(find(id));
  }

  @Override
  public List<TransactionView> all(String sort) {
    Comparator<Entry> order =
        switch (sort) {
          case "date" -> Comparator.comparing(Entry::getTransactionDate);
          case "amount" -> byAmount;
          default -> throw new InvalidTransactionException("Choose amount or date");
        };
    return views(entries.findAll().stream().sorted(order.reversed()).toList());
  }

  @Override
  public List<TransactionView> category(Category category) {
    return views(entries.findByCategory(category));
  }

  @Override
  public List<TransactionView> type(TransactionType type) {
    return views(entries.findByTransactionType(type));
  }

  @Override
  public List<TransactionView> filter(LocalDate startDate, LocalDate endDate) {
    if (startDate.isAfter(endDate)) throw new InvalidTransactionException("Start must precede end");
    return views(entries.findByTransactionDateBetween(startDate, endDate));
  }

  @Override
  public List<TransactionView> top() {
    return views(expenses().stream().sorted(byAmount.reversed()).limit(3).toList());
  }

  @Override
  public TransactionView max() {
    return expenses().stream()
        .max(byAmount)
        .map(TransactionView::from)
        .orElseThrow(() -> new TransactionNotFoundException("No expenses"));
  }

  @Override
  public TransactionView min() {
    return expenses().stream()
        .min(byAmount)
        .map(TransactionView::from)
        .orElseThrow(() -> new TransactionNotFoundException("No expenses"));
  }

  @Override
  public Summary summary() {
    var rows = new ArrayList<>(entries.findAll());
    var income = sum(rows, TransactionType.INCOME);
    var spent = sum(rows, TransactionType.EXPENSE);
    return new Summary(income, spent, income.subtract(spent));
  }

  @Override
  public Map<Category, BigDecimal>
      categories() { // Group rows by category and add their amounts within each group.
    return expenses().stream()
        .collect(
            groupingBy(
                Entry::getCategory,
                HashMap::new,
                reducing(BigDecimal.ZERO, Entry::getAmount, BigDecimal::add)));
  }

  @Override
  public Set<Category> unique() {
    return expenses().stream().map(Entry::getCategory).distinct().collect(toSet());
  }

  @Override
  public Map<String, BigDecimal> sqlCategories() {
    return reports.categories();
  }

  @Override
  public Summary monthly(int year, int month) {
    return reports.monthly(year, month);
  }
}
