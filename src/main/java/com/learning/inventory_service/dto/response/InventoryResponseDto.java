package com.learning.inventory_service.dto.response;

import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public record InventoryResponseDto(

        Long productId,

        Long totalQuantity,

        Long reservedQuantity,

        Long availableQuantity,

        LocalDateTime updateAt

) {
}
