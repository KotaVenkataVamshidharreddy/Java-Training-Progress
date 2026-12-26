package com.practice.studentbatch.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResultReports {
  private final JdbcTemplate jdbc;

  public Map<String, Object> summary(String id) {
    return jdbc.queryForObject(
"""
select count(*), coalesce(sum(case when result_status='PASS' then 1 else 0 end),0),
coalesce(max(percentage),0),coalesce(round(avg(percentage),2),0),
(select count(*) from rejected_records where import_id=?)
from student_results where import_id=?
""",
        (rs, n) -> {
          long valid = rs.getLong(1), passed = rs.getLong(2), rejected = rs.getLong(5);
          var result = new LinkedHashMap<String, Object>();
          result.put("totalRecords", valid + rejected);
          result.put("processedRecords", valid);
          result.put("passedStudents", passed);
          result.put("failedStudents", valid - passed);
          result.put("rejectedRecords", rejected);
          result.put("highestPercentage", rs.getBigDecimal(3));
          result.put("averagePercentage", rs.getBigDecimal(4));
          result.put(
              "passPercentage",
              valid == 0
                  ? BigDecimal.ZERO
                  : BigDecimal.valueOf(100 * passed)
                      .divide(BigDecimal.valueOf(valid), 2, RoundingMode.HALF_UP));
          return result;
        },
        id,
        id);
  }

  public List<Map<String, Object>> grades(String id) {
    return jdbc.queryForList(
        "select grade,count(*) students from student_results where import_id=? group by grade order"
            + " by grade",
        id);
  }
}
