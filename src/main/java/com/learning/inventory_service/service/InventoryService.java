package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.response.InventoryResponseDto;

import java.util.List;

public interface InventoryService {

    List<InventoryResponseDto> getAllInventory();

    InventoryResponseDto getInventoryByProductId(long productId);
}
