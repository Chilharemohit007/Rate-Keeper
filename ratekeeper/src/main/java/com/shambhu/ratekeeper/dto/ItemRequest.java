package com.shambhu.ratekeeper.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemRequest {
    @NotBlank
    private String name;
    @NotBlank private String unit;
    private String category;
    private String brand;
}

