package com.shambhu.ratekeeper.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class RateRequest {

    @NotNull
    private Long itemId;

    @NotNull
    private LocalDate date;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal rate;

    private String source;

    private String notes;
}

