package com.learning.inventory_service.service.impl;

import com.learning.inventory_service.dto.ReservationStatus;
import com.learning.inventory_service.dto.request.InventoryReservationDto;
import com.learning.inventory_service.dto.request.InventoryReservationItemDto;
import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.entity.Reservation;
import com.learning.inventory_service.exception.InSufficientStockException;
import com.learning.inventory_service.exception.InventoryNotFoundException;
import com.learning.inventory_service.repository.InventoryRepository;
import com.learning.inventory_service.repository.ReservationRepository;
import com.learning.inventory_service.service.ReservationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final InventoryRepository inventoryRepository;

    private final ReservationRepository reservationRepository;

    private final InventoryServiceImpl inventoryService;

    public ReservationServiceImpl(InventoryRepository inventoryRepository, ReservationRepository reservationRepository, InventoryServiceImpl inventoryService) {
        this.inventoryRepository = inventoryRepository;
        this.reservationRepository = reservationRepository;
        this.inventoryService = inventoryService;
    }

    @Override
    @Transactional
    public String reserveItem( InventoryReservationDto dto, String correlationId) {

        Long orderId = dto.orderId();

        List<InventoryReservationItemDto> items = dto.items();

        for (InventoryReservationItemDto item:items){
            Reservation reservation = new Reservation();
            reservation.setStatus(ReservationStatus.RESERVED);
            reservation.setQuantity(item.quantity());
            reservation.setProductId(item.productId());
            reservation.setOrderId(orderId);
            reservation.setCorrelationID(correlationId);
            reservation.setUpdatedAt(LocalDateTime.now());
            reservationRepository.save(reservation);
            reserveStock(item.productId(),item.quantity());
        }

        return "Success";
    }

    public void reserveStock(Long productId, Long quantity) {

        Inventory inventory = inventoryRepository
                .findByProductId(productId)
                .orElseThrow(() ->
                        new InventoryNotFoundException("Inventory not found"));

        if (inventory.getAvailableQuantity() < quantity) {
            throw new InSufficientStockException("Insufficient stock");
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() - quantity
        );

        inventory.setReservedQuantity(
                inventory.getReservedQuantity() + quantity
        );

        inventoryRepository.save(inventory);
    }
}
