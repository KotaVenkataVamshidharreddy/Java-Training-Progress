package com.practice.studentbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;
import lombok.Getter;

@Entity
@Getter
@Table(
    name = "rejected_records",
    uniqueConstraints = @UniqueConstraint(columnNames = {"import_id", "line_number"}))
public class RejectedRecord {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "import_id")
  private String importId;

  private Long studentId;

  @Column(name = "line_number")
  private Integer lineNumber;

  @Lob private String rawData;
  private String rejectionReason;
  private LocalDateTime rejectedAt;
}
