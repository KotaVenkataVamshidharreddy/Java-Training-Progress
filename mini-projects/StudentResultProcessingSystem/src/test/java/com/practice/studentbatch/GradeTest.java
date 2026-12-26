package com.practice.studentbatch;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.practice.studentbatch.batch.processor.GradeProcessor;
import com.practice.studentbatch.batch.reader.StudentMapper;
import com.practice.studentbatch.enums.ResultStatus;
import com.practice.studentbatch.exception.InvalidMarksException;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

class GradeTest {
  JdbcTemplate jdbc = mock(JdbcTemplate.class);
  GradeProcessor processor = new GradeProcessor("TEST", jdbc);

  @BeforeEach
  void setup() {
    when(jdbc.queryForObject(anyString(), eq(Integer.class), eq("TEST"), anyLong())).thenReturn(0);
  }

  StudentMapper mapper = new StudentMapper();

  @Test
  void grades() {
    assertEquals(
        List.of("A+", "A", "B", "C", "D", "E"),
        List.of(270, 240, 210, 180, 150, 105).stream().map(GradeProcessor::grade).toList());
  }

  @Test
  void rounding() throws Exception {
    var r = processor.process(mapper.mapLine("4,Priya,95,98,96", 2));
    assertEquals(289, r.getTotalMarks());
    assertEquals(new BigDecimal("96.33"), r.getPercentage());
    assertEquals("A+", r.getGrade());
  }

  @Test
  void failed() throws Exception {
    var r = processor.process(mapper.mapLine("1,Lee,34,100,100", 2));
    assertEquals(ResultStatus.FAIL, r.getResultStatus());
    assertEquals("F", r.getGrade());
  }

  @Test
  void invalid() {
    for (String value : List.of("-1", "101", "", "bad"))
      assertThrows(
          InvalidMarksException.class,
          () -> processor.process(mapper.mapLine("1,Lee,40,50," + value, 2)));
  }
}
