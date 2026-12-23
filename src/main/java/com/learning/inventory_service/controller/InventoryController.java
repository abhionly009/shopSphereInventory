package com.learning.inventory_service.controller;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.dto.response.InventoryResponseDto;
import com.learning.inventory_service.service.impl.InventoryServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryServiceImpl inventoryService;

    public InventoryController(InventoryServiceImpl inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/create")
    public ResponseEntity<InventoryResponseDto> createInventory(@RequestBody InventoryRequestDto inventoryRequestDto){

       return ResponseEntity.ok(inventoryService.saveInventory(inventoryRequestDto));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<InventoryResponseDto>> getAllInventory(){
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    //Get inventory by product ID
    @GetMapping("/get/{productId}")
    public ResponseEntity<InventoryResponseDto> getInventoryByProductId(@PathVariable Long productId){
        return ResponseEntity.ok(inventoryService.getInventoryByProductId(productId));
    }

    // Adjust stock quantity
    @PatchMapping("/{productId}/stock/{quantity}")
    public ResponseEntity<InventoryResponseDto> updateStock(@PathVariable Long productId, @PathVariable Long quantity){

        return ResponseEntity.ok(inventoryService.updateStock(productId,quantity));
    }
}
