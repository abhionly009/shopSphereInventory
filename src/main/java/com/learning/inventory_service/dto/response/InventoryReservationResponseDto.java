package com.learning.inventory_service.dto.response;

import com.learning.inventory_service.dto.request.InventoryReservationItemDto;

import java.util.List;

public record InventoryReservationResponseDto(
Long reservationId,
List<InventoryReservationItemDto> items,
Long order_id,
Long correlationId,
int totalProduct
) {
}
