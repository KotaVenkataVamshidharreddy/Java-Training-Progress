package com.practice.expensetracker.dto;

import com.practice.expensetracker.enums.Category;
import com.practice.expensetracker.enums.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(
    @NotBlank @Size(max = 255) String description,
    @NotNull @Positive @Digits(integer = 17, fraction = 2) BigDecimal amount,
    @NotNull TransactionType transactionType,
    @NotNull Category category,
    @NotNull @PastOrPresent LocalDate transactionDate) {}
