package com.practice.banking.exception;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiErrors {
  @ExceptionHandler(TransactionFailedException.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  Map<String, String> failure(TransactionFailedException e) {
    return Map.of("message", e.getMessage());
  }

  @ExceptionHandler(AccountNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  Map<String, String> missing(RuntimeException e) {
    return Map.of("message", e.getMessage());
  }

  @ExceptionHandler({
    IllegalArgumentException.class,
    InsufficientBalanceException.class,
    InvalidAmountException.class,
    InactiveAccountException.class,
    SameAccountTransferException.class,
    MinimumBalanceException.class
  })
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  Map<String, String> invalid(RuntimeException e) {
    return Map.of("message", e.getMessage());
  }

  @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  Map<String, String> validation(org.springframework.web.bind.MethodArgumentNotValidException e) {
    var error = e.getBindingResult().getFieldError();
    return Map.of("message", error.getField() + " " + error.getDefaultMessage());
  }
}
