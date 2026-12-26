package com.practice.studentbatch.repository;

import com.practice.studentbatch.entity.StudentResult;
import com.practice.studentbatch.enums.ResultStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Results extends JpaRepository<StudentResult, Long> {
  List<StudentResult> findByImportId(String id);

  Optional<StudentResult> findByImportIdAndStudentId(String id, Long student);

  List<StudentResult> findByImportIdAndResultStatus(String id, ResultStatus status);

  List<StudentResult> findTop3ByImportIdOrderByPercentageDescStudentIdAsc(String id);
}
