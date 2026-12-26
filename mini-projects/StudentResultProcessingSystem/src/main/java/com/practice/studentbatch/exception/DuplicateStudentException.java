package com.practice.studentbatch.exception;


public class DuplicateStudentException extends InvalidStudentException {
  public DuplicateStudentException(String message) {
    super(message);
  }
}
