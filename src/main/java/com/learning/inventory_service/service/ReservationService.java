package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.request.InventoryReservationDto;

public interface ReservationService {

    String reserveItem( InventoryReservationDto dto, String correlationId);

}
