package com.practice.studentbatch.dto;


public record StudentLine(int line, String raw, String[] fields) {
  public Long studentId() {
    try {
      return Long.valueOf(fields[0]);
    } catch (NumberFormatException e) {
      return null;
    }
  }
}
