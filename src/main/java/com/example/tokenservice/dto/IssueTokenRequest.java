package com.example.tokenservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record IssueTokenRequest(
        @Size(max = 120) String createdBy,
        @Min(8) @Max(64) Integer length
) {}