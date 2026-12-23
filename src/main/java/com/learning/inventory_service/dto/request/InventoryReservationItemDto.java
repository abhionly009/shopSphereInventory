package com.learning.inventory_service.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record InventoryReservationItemDto(
        @NotNull
         Long productId,

                @NotNull
                @Positive
                 Long quantity
) {
}
