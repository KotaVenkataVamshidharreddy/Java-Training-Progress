package com.practice.studentbatch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ImportRequest(
    @NotBlank @Pattern(regexp = "[A-Z0-9_-]{1,50}") String importId, @NotBlank String inputFile) {}
