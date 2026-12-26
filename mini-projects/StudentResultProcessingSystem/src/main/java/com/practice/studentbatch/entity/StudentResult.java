package com.practice.studentbatch.entity;

import com.practice.studentbatch.enums.ResultStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
    name = "student_results",
    uniqueConstraints = @UniqueConstraint(columnNames = {"import_id", "student_id"}))
public class StudentResult {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "import_id")
  private String importId;

  @Column(name = "student_id")
  private Long studentId;

  private String studentName;
  private Integer maths, physics, chemistry, totalMarks;

  @Column(precision = 5, scale = 2)
  private BigDecimal percentage;

  private String grade;

  @Enumerated(EnumType.STRING)
  private ResultStatus resultStatus;

  private LocalDateTime processedAt;
}
