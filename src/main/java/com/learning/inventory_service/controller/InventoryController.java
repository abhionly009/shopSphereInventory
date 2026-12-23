package com.learning.inventory_service.controller;

import com.learning.inventory_service.dto.request.InventoryRequestDto;
import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.service.InventoryServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class InventoryController {

    private final InventoryServiceImpl inventoryService;

    public InventoryController(InventoryServiceImpl inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createInventory(@RequestBody InventoryRequestDto inventoryRequestDto){

       return ResponseEntity.ok(inventoryService.saveInventory(inventoryRequestDto));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Inventory>> getAllInventory(){
        return  ResponseEntity.ok(inventoryService.getAllInventory());
    }
}
