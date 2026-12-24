package com.learning.inventory_service.dto.response;

import java.time.LocalDateTime;

public record InventoryResponse(
        Long reservationId,
        Long productId,



        Long availableQuantity,

        LocalDateTime updateAt
) {
}
