package com.shambhu.ratekeeper.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RateDTO {
    private Long id;
    private Long itemId;
    private String itemName;
    private LocalDate date;
    private BigDecimal rate;
    private String source;
    private String notes;
    private String addedBy;
}

