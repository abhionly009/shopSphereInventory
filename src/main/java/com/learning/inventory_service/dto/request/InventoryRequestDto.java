package com.learning.inventory_service.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record InventoryRequestDto(
@NotNull(message = "Product Id is Required")
Long productId,

@NotNull(message = "Quantity is required")
@PositiveOrZero(message = "Quantity can not be negative")
Long totalQuality

) {
}
