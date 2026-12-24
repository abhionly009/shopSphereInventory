package com.learning.inventory_service.controller;

import com.learning.inventory_service.dto.request.InventoryReservationDto;
import com.learning.inventory_service.entity.Reservation;
import com.learning.inventory_service.service.impl.ReservationServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class ReservationController {

    private final ReservationServiceImpl reservationService;

    public ReservationController(ReservationServiceImpl reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/reservations/{correlationId}")
    public ResponseEntity<List<Reservation>> createReservation(@Valid @RequestBody InventoryReservationDto reservationDto,  @PathVariable String correlationId){
       return ResponseEntity.ok( reservationService.reserveItem(reservationDto,correlationId));
    }

    @GetMapping("/reservations/{reservationId}")
    public ResponseEntity<List<Reservation>> getReservationById(@PathVariable String reservationId ){
       return ResponseEntity.ok(reservationService.getReservationById(reservationId));
    }
}
