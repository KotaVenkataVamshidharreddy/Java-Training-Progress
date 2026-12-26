package com.practice.studentbatch.repository;

import com.practice.studentbatch.entity.RejectedRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Rejections extends JpaRepository<RejectedRecord, Long> {
  List<RejectedRecord> findByImportIdOrderByLineNumber(String id);
}
