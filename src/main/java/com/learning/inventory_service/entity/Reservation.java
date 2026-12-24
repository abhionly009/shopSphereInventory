package com.learning.inventory_service.entity;

import com.learning.inventory_service.dto.ReservationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String reservationId;

    private Long productId = 0L;

    private Long orderId = 0L;

    private Long quantity= 0L;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    private LocalDateTime updatedAt;

    private String CorrelationID;
}
