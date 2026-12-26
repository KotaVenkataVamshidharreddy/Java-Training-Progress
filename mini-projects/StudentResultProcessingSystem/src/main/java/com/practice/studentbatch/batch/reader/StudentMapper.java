package com.practice.studentbatch.batch.reader;

import com.practice.studentbatch.dto.StudentLine;
import com.practice.studentbatch.exception.InvalidStudentException;
import org.springframework.batch.infrastructure.item.file.LineMapper;
import org.springframework.batch.infrastructure.item.file.mapping.FieldSetMapper;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;

public class StudentMapper implements LineMapper<StudentLine> {
  private final DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
  private final FieldSetMapper<String[]> fields = set -> set.getValues();

  public StudentMapper() {
    tokenizer.setNames("studentId", "name", "maths", "physics", "chemistry");
  }

  @Override
  public StudentLine mapLine(String line, int number) throws Exception {
    if (line.chars().filter(c -> c == '"').count() % 2 != 0)
      throw new InvalidStudentException("Unclosed quote");
    return new StudentLine(number, line, fields.mapFieldSet(tokenizer.tokenize(line)));
  }
}
