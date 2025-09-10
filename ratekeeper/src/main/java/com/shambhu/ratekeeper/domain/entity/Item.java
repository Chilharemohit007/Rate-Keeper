package com.shambhu.ratekeeper.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "items", uniqueConstraints = {
        @UniqueConstraint(name="uk_item_name_brand", columnNames = {"name", "brand"})
})
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g., Rice

    @Column(nullable = false)
    private String unit; // e.g., kg, litre, packet

    private String category; // e.g., Grains, Oil

    private String brand; // optional

    @Builder.Default
    private boolean active = true;

    @Column(nullable = false)
    private Instant createdAt;

    @PrePersist void onCreate(){ this.createdAt = Instant.now(); }
}

