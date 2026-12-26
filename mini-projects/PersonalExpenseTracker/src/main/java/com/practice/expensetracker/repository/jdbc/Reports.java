package com.practice.expensetracker.repository.jdbc;

import com.practice.expensetracker.dto.Summary;
import com.practice.expensetracker.exception.InvalidTransactionException;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class Reports {
  private final JdbcTemplate jdbc;

  public Map<String, BigDecimal> categories() {
    Map<String, BigDecimal> totals = new HashMap<>();
    jdbc.query(
        "select category,sum(amount) from financial_transactions where transaction_type=? group by"
            + " category",
        rs -> {
          totals.put(rs.getString(1), rs.getBigDecimal(2));
        },
        "EXPENSE");
    return totals;
  }

  public Summary monthly(int year, int month) {
    try {
      var start = LocalDate.of(year, month, 1);
      return jdbc.queryForObject(
          "select coalesce(sum(case when transaction_type='INCOME' then amount else 0"
              + " end),0),coalesce(sum(case when transaction_type='EXPENSE' then amount else 0"
              + " end),0) from financial_transactions where transaction_date>=? and"
              + " transaction_date<?",
          (rs, n) ->
              new Summary(
                  rs.getBigDecimal(1),
                  rs.getBigDecimal(2),
                  rs.getBigDecimal(1).subtract(rs.getBigDecimal(2))),
          start,
          start.plusMonths(1));
    } catch (DateTimeException e) {
      throw new InvalidTransactionException("Invalid year or month");
    }
  }
}
