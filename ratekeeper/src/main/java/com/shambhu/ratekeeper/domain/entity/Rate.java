package com.shambhu.ratekeeper.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "rates", uniqueConstraints = {
        @UniqueConstraint(name="uk_item_date", columnNames = {"item_id", "rate_date"})
})
public class Rate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private Item item;

    @Column(name = "rate_date", nullable = false)
    private LocalDate rateDate; // the day this buying rate applies

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal rate; // e.g., 45.50

    private String source; // market name / vendor

    private String notes; // optional

    private String addedBy; // captured from JWT subject

    @Column(nullable = false)
    private Instant createdAt;

    @PrePersist void onCreate(){ this.createdAt = Instant.now(); }
}

