package com.learning.inventory_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory",uniqueConstraints = {
        @UniqueConstraint(columnNames = "product_id")
})
@Getter
@Setter
@NoArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @NotNull
    @Column(name = "product_id", nullable = false)
    Long productId;

    @NotNull
    @Column(name = "totalQuantity",nullable = false)
    Long totalQuantity = 0L;

    Long reservedQuantity = 0L;

    Long availableQuantity = 0L;

    LocalDateTime updatedAt;


}
