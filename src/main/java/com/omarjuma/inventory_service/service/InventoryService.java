package com.omarjuma.inventory_service.service;

import com.omarjuma.inventory_service.exception.ResourceNotFoundException;
import com.omarjuma.inventory_service.model.Inventory;
import com.omarjuma.inventory_service.model.InventoryRequestDto;
import com.omarjuma.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public boolean isInStock(String sku, Integer quantity) {
        boolean isInStock = inventoryRepository.existsBySkuAndQuantityIsGreaterThanEqual(sku, quantity);
        log.info("{} is it present? -> {}", sku, isInStock);
        return isInStock;
    }

    public Inventory createInventory(InventoryRequestDto requestDto){
            Instant now = Instant.now();
            Inventory toInventory = new Inventory();
            toInventory.setProductId(requestDto.getProductId());
            toInventory.setQuantity(requestDto.getQuantity());
            toInventory.setReservedQuantity(requestDto.getReservedQuantity());
            toInventory.setSku(requestDto.getSku());
            toInventory.setCreatedAt(now);
            toInventory.setUpdatedAt(now);
            Inventory newItem = inventoryRepository.save(toInventory);
            log.info("The created inventory item {}", newItem);
            return newItem;
    }

    public void deleteItem(Long id){
       Inventory inventory =  inventoryRepository.findById(id).orElseThrow(()->
               new ResourceNotFoundException("inventory item with id "+ id+ " wasn't found"));
       inventoryRepository.delete(inventory);
       log.info("Inventory item with id {} has been successfully deleted", id);
    }


}
