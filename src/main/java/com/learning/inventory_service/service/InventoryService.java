package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.request.AdjustStockRequestDto;
import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.dto.response.InventoryResponseDto;

import java.util.List;

public interface InventoryService {

    List<InventoryResponseDto> getAllInventory();

    InventoryResponseDto getInventoryByProductId(Long productId);

    InventoryResponseDto updateStock(Long productId, AdjustStockRequestDto adjustStockRequestDto);

    InventoryResponseDto saveInventory(InventoryRequestDto inventory);
}
