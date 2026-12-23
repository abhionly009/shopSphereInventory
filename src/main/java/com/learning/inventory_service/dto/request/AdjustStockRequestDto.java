package com.learning.inventory_service.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record AdjustStockRequestDto(
        @NotNull(message = "Quantity is required")
        @PositiveOrZero(message = "Quantity should be positive")
        Long quantity
) {
}
