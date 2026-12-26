package com.practice.expensetracker.config;

import com.practice.expensetracker.dto.TransactionView;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
@lombok.extern.slf4j.Slf4j
public class CreationMetrics {
  private final MeterRegistry metrics;

  @TransactionalEventListener
  public void created(TransactionView view) {
    metrics.counter("expenses.transactions.created").increment();
    log.info("Created transaction {}", view.id());
  }
}
