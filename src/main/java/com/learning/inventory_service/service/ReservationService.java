package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.request.InventoryReservationDto;
import com.learning.inventory_service.entity.Reservation;

import java.util.List;

public interface ReservationService {

    List<Reservation> reserveItem( InventoryReservationDto dto, String correlationId);

    List<Reservation> getReservationById(String reservationId);

}
