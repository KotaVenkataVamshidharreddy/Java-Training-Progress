package com.practice.expensetracker.service;

import com.practice.expensetracker.dto.Summary;
import com.practice.expensetracker.dto.TransactionRequest;
import com.practice.expensetracker.dto.TransactionView;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface TransactionService {
  TransactionView add(TransactionRequest request);

  TransactionView update(Long id, TransactionRequest request);

  void delete(Long id);

  TransactionView get(Long id);

  List<TransactionView> all(String sort);

  List<TransactionView> category(Category category);

  List<TransactionView> type(TransactionType type);

  List<TransactionView> filter(LocalDate startDate, LocalDate endDate);

  List<TransactionView> top();

  TransactionView max();

  TransactionView min();

  Summary summary();

  Map<Category, BigDecimal> categories();

  Set<Category> unique();

  Map<String, BigDecimal> sqlCategories();

  Summary monthly(int year, int month);
}
