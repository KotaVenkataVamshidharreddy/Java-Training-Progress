package com.practice.expensetracker.repository;

import com.practice.expensetracker.entity.Entry;
import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Entries extends JpaRepository<Entry, Long> {
  List<Entry> findByCategory(Category category);

  List<Entry> findByTransactionType(TransactionType type);

  List<Entry> findByTransactionDateBetween(LocalDate start, LocalDate end);
}
