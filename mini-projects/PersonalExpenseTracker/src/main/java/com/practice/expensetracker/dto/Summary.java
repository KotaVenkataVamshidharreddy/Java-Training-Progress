package com.practice.expensetracker.dto;

import java.math.BigDecimal;

public record Summary(
    BigDecimal totalIncome, BigDecimal totalExpenses, BigDecimal remainingBalance) {}
