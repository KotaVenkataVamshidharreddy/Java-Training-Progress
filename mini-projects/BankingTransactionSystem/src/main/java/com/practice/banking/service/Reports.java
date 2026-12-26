package com.practice.banking.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
public class Reports {
  private final JdbcTemplate jdbc;

  public List<Map<String, Object>> daily(LocalDate date) {
    return jdbc.queryForList(
        "select transaction_type,count(*) operations,sum(amount) total from bank_transactions where"
            + " transaction_date>=? and transaction_date<? group by transaction_type",
        date,
        date.plusDays(1));
  }

  public Map<String, Object> statement(Long id, LocalDate start, LocalDate end) {
    if (end.isBefore(start)) throw new IllegalArgumentException("Invalid date interval");
    String filter =
        " from bank_transactions where (source_account_id=? or destination_account_id=?) and"
            + " transaction_date>=? and transaction_date<?";
    Object[] args = {id, id, start, end.plusDays(1)};
    return Map.of(
        "history",
        jdbc.queryForList("select *" + filter + " order by transaction_date", args),
        "totals",
        jdbc.queryForMap(
            "select coalesce(sum(case when transaction_type='DEPOSIT' then amount else 0 end),0)"
                + " deposits,coalesce(sum(case when transaction_type='WITHDRAWAL' then amount else"
                + " 0 end),0) withdrawals"
                + filter,
            args));
  }
}
