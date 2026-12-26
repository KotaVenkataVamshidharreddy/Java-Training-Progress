package com.practice.expensetracker.controller;

import com.practice.expensetracker.dto.Summary;
import com.practice.expensetracker.dto.TransactionRequest;
import com.practice.expensetracker.dto.TransactionView;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import com.practice.expensetracker.service.TransactionService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TransactionController {
  private final TransactionService service;

  @PostMapping("/transactions")
  @ResponseStatus(HttpStatus.CREATED)
  public TransactionView add(@Valid @RequestBody TransactionRequest request) {
    return service.add(request);
  }

  @PutMapping("/transactions/{id}")
  public TransactionView update(
      @PathVariable Long id, @Valid @RequestBody TransactionRequest request) {
    return service.update(id, request);
  }

  @DeleteMapping("/transactions/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }

  @GetMapping("/transactions/{id}")
  public TransactionView get(@PathVariable Long id) {
    return service.get(id);
  }

  @GetMapping("/transactions")
  public List<TransactionView> all(@RequestParam(defaultValue = "date") String sort) {
    return service.all(sort);
  }

  @GetMapping("/transactions/category/{category}")
  public List<TransactionView> category(@PathVariable Category category) {
    return service.category(category);
  }

  @GetMapping("/transactions/type/{type}")
  public List<TransactionView> type(@PathVariable TransactionType type) {
    return service.type(type);
  }

  @GetMapping("/transactions/filter")
  public List<TransactionView> filter(
      @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
    return service.filter(startDate, endDate);
  }

  @GetMapping("/transactions/top-expenses")
  public List<TransactionView> top() {
    return service.top();
  }

  @GetMapping("/transactions/highest-expense")
  public TransactionView max() {
    return service.max();
  }

  @GetMapping("/transactions/lowest-expense")
  public TransactionView min() {
    return service.min();
  }

  @GetMapping("/reports/summary")
  public Summary summary() {
    return service.summary();
  }

  @GetMapping("/reports/category-wise")
  public Map<Category, BigDecimal> categories() {
    return service.categories();
  }

  @GetMapping("/reports/categories")
  public Set<Category> unique() {
    return service.unique();
  }

  @GetMapping("/reports/category-wise-jdbc")
  public Map<String, BigDecimal> sqlCategories() {
    return service.sqlCategories();
  }

  @GetMapping("/reports/monthly")
  public Summary monthly(@RequestParam int year, @RequestParam int month) {
    return service.monthly(year, month);
  }
}
