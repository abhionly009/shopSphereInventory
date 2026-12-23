package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.dto.response.InventoryResponseDto;
import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.mapper.InventoryMapper;
import com.learning.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService{
    private final InventoryRepository inventoryRepository;

    private final InventoryMapper inventoryMapper;
    public InventoryServiceImpl(InventoryRepository inventoryRepository, InventoryMapper inventoryMapper) {
        this.inventoryRepository = inventoryRepository;
        this.inventoryMapper = inventoryMapper;
    }

    public InventoryResponseDto saveInventory(InventoryRequestDto requestDto){
        Inventory inventory = inventoryMapper.toEntity(requestDto);
        Inventory saved =  inventoryRepository.save(inventory);
        System.out.println(saved.getAvailableQuantity());
//        Long availableQuantity = saved.getAvailableQuantity() + saved.getTotalQuantity() - saved.getReservedQuantity();
//        saved.setAvailableQuantity(availableQuantity);

        return inventoryMapper.toResponse(saved);
    }

    @Override
    public List<InventoryResponseDto> getAllInventory() {

        List<Inventory>  inventories = inventoryRepository.findAll();
        return inventoryMapper.toResponseList(inventories);
    }

    @Override
    public InventoryResponseDto getInventoryByProductId(long productId) {
        Inventory inventory = inventoryRepository.findByProductId(productId);
        return inventoryMapper.toResponse(inventory);
    }


}
