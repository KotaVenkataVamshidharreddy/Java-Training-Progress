package com.practice.banking.exception;


public class TransactionFailedException extends RuntimeException {
  public TransactionFailedException(String message) {
    super(message);
  }
}
