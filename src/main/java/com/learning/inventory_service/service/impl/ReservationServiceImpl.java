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
import java.util.UUID;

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
    public List<Reservation> reserveItem( InventoryReservationDto dto, String correlationId) {

        Long orderId = dto.orderId();

        List<InventoryReservationItemDto> items = dto.items();
        String reservationId = UUID.randomUUID().toString();

        for (InventoryReservationItemDto item:items){
            Reservation reservation = new Reservation();
            reservation.setStatus(ReservationStatus.RESERVED);
            reservation.setQuantity(item.quantity());
            reservation.setProductId(item.productId());
            reservation.setOrderId(orderId);
            reservation.setCorrelationID(correlationId);
            reservation.setUpdatedAt(LocalDateTime.now());
            reservation.setReservationId(reservationId);
            reservationRepository.save(reservation);
            reserveStock(item.productId(),item.quantity());
        }

        return reservationRepository.findByReservationId(reservationId);
    }

    @Override
    public List<Reservation> getReservationById(String reservationId) {

        return reservationRepository.findByReservationId(reservationId);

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
