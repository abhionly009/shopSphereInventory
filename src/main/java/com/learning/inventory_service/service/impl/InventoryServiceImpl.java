package com.learning.inventory_service.service.impl;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.dto.response.InventoryResponseDto;
import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.exception.InventoryNotFoundException;
import com.learning.inventory_service.mapper.InventoryMapper;
import com.learning.inventory_service.repository.InventoryRepository;
import com.learning.inventory_service.service.InventoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;

    private final InventoryMapper inventoryMapper;

    public InventoryServiceImpl(InventoryRepository inventoryRepository, InventoryMapper inventoryMapper) {
        this.inventoryRepository = inventoryRepository;
        this.inventoryMapper = inventoryMapper;
    }

    public InventoryResponseDto saveInventory(InventoryRequestDto requestDto){
        Inventory inventory = inventoryMapper.toEntity(requestDto);
        Inventory saved =  inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(saved);
    }

    @Override
    public List<InventoryResponseDto> getAllInventory() {

        List<Inventory>  inventories = inventoryRepository.findAll();
        return inventoryMapper.toResponseList(inventories);
    }

    @Override
    public InventoryResponseDto getInventoryByProductId(Long productId) {
       Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(()->{
                    throw new InventoryNotFoundException("No Inventory found with Id " + productId);
                });
        return inventoryMapper.toResponse(inventory);
    }


    @Override
    public InventoryResponseDto updateStock(Long productId, Long quantity) {
        Inventory inventory =
                inventoryRepository
                .findByProductId(productId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Inventory not found for product ID: " + productId
                        )
                );

        Long newQuantity = quantity;

        if (newQuantity < inventory.getReservedQuantity()) {
            throw new IllegalArgumentException(
                    "Stock cannot be lower than reserved quantity"
            );
        }

        Long totalQuantity = inventory.getAvailableQuantity() + newQuantity;
        inventory.setTotalQuantity(totalQuantity);

        inventory.setAvailableQuantity(
                totalQuantity - inventory.getReservedQuantity()
        );

        return inventoryMapper.toResponse(
                inventoryRepository.save(inventory)
        );
    }


}
