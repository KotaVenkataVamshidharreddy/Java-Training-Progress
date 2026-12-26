package com.practice.studentbatch.controller;

import com.practice.studentbatch.dto.ImportRequest;
import com.practice.studentbatch.dto.RejectedRecordView;
import com.practice.studentbatch.dto.StudentResultView;
import com.practice.studentbatch.enums.ResultStatus;
import com.practice.studentbatch.exception.ImportNotFoundException;
import com.practice.studentbatch.repository.Rejections;
import com.practice.studentbatch.repository.Results;
import com.practice.studentbatch.service.Imports;
import com.practice.studentbatch.service.ResultReports;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BatchController {
  private final Imports imports;
  private final Results results;
  private final Rejections rejects;
  private final ResultReports reports;

  @PostMapping("/batch/start")
  @ResponseStatus(HttpStatus.ACCEPTED)
  public Map<String, Object> start(@Valid @RequestBody ImportRequest request) throws Exception {
    return imports.start(request);
  }

  @PostMapping("/batch/restart/{executionId}")
  @ResponseStatus(HttpStatus.ACCEPTED)
  public Map<String, Object> restart(@PathVariable long executionId) throws Exception {
    return imports.restart(executionId);
  }

  @GetMapping("/batch/status/{executionId}")
  public Map<String, Object> status(@PathVariable long executionId) {
    return imports.status(executionId);
  }

  @GetMapping("/batch/history")
  public List<Map<String, Object>> history() {
    return imports.history();
  }

  @GetMapping("/results")
  public List<StudentResultView> all(@RequestParam String importId) {
    return results.findByImportId(importId).stream().map(StudentResultView::from).toList();
  }

  @GetMapping("/results/{studentId}")
  public StudentResultView one(@RequestParam String importId, @PathVariable long studentId) {
    return StudentResultView.from(
        results
            .findByImportIdAndStudentId(importId, studentId)
            .orElseThrow(() -> new ImportNotFoundException("Student not found")));
  }

  @GetMapping("/results/passed")
  public List<StudentResultView> passed(@RequestParam String importId) {
    return results.findByImportIdAndResultStatus(importId, ResultStatus.PASS).stream()
        .map(StudentResultView::from)
        .toList();
  }

  @GetMapping("/results/failed")
  public List<StudentResultView> failed(@RequestParam String importId) {
    return results.findByImportIdAndResultStatus(importId, ResultStatus.FAIL).stream()
        .map(StudentResultView::from)
        .toList();
  }

  @GetMapping("/results/top")
  public List<StudentResultView> top(@RequestParam String importId) {
    return results.findTop3ByImportIdOrderByPercentageDescStudentIdAsc(importId).stream()
        .map(StudentResultView::from)
        .toList();
  }

  @GetMapping("/reports/summary")
  public Map<String, Object> summary(@RequestParam String importId) {
    return reports.summary(importId);
  }

  @GetMapping("/reports/grade-wise")
  public List<Map<String, Object>> grades(@RequestParam String importId) {
    return reports.grades(importId);
  }

  @GetMapping("/reports/rejected")
  public List<RejectedRecordView> rejected(@RequestParam String importId) {
    return rejects.findByImportIdOrderByLineNumber(importId).stream()
        .map(RejectedRecordView::from)
        .toList();
  }
}
