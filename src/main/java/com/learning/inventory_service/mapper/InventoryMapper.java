package com.learning.inventory_service.mapper;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.dto.response.InventoryResponseDto;
import com.learning.inventory_service.entity.Inventory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class InventoryMapper {
    public Inventory toEntity(InventoryRequestDto request) {

        Inventory inventory = new Inventory();
        inventory.setProductId(request.productId());
        inventory.setTotalQuantity(request.totalQuality());
        inventory.setAvailableQuantity(request.totalQuality());
        inventory.setUpdatedAt(LocalDateTime.now());
        return inventory;
    }

    public InventoryResponseDto toResponse(Inventory inventory) {

        return new InventoryResponseDto(
                inventory.getProductId(),
                inventory.getTotalQuantity(),
                inventory.getReservedQuantity(),
                inventory.getAvailableQuantity(),
                inventory.getUpdatedAt()
        );
    }

    public List<InventoryResponseDto> toResponseList(List<Inventory> inventories){
        List<InventoryResponseDto> inventoryResponseDtoList = new ArrayList<>();

        for(Inventory inventory : inventories){
            inventoryResponseDtoList.add(toResponse(inventory));
        }

        return inventoryResponseDtoList;
    }
}
