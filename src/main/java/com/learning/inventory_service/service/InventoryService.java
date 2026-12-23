package com.learning.inventory_service.service;

import com.learning.inventory_service.entity.Inventory;

import java.util.List;

public interface InventoryService {

    List<Inventory> getAllInventory();
}
