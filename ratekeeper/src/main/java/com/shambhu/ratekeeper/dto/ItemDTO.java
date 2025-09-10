package com.shambhu.ratekeeper.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemDTO {
    private Long id;
    private String name;
    private String unit;
    private String category;
    private String brand;
    private boolean active;
}

