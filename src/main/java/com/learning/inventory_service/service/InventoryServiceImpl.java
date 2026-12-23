package com.learning.inventory_service.service;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService{
    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public String saveInventory(InventoryRequestDto requestDto){
        Inventory inventory = new Inventory();
        inventory.setProductId(requestDto.productId());
        inventory.setTotalQuantity(requestDto.totalQuality());
       Inventory saved =  inventoryRepository.save(inventory);
       return "success";
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
}
