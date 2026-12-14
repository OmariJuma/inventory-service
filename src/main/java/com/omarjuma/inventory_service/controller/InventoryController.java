package com.omarjuma.inventory_service.controller;

import com.omarjuma.inventory_service.exception.GlobalExceptionHandler;
import com.omarjuma.inventory_service.model.Inventory;
import com.omarjuma.inventory_service.model.InventoryRequestDto;
import com.omarjuma.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public boolean isInStock(@RequestParam String sku, @RequestParam Integer quantity) {
        return inventoryService.isInStock(sku, quantity);
    }

    @PostMapping
    public ResponseEntity<Inventory> createInventoryItem(@RequestBody InventoryRequestDto inventoryRequest) {
        return ResponseEntity.status(201).body(inventoryService.createInventory(inventoryRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteItemFromInventory(@PathVariable Long id){
        inventoryService.deleteItem(id);
         return ResponseEntity.ok("deleted successfully");
    }


}
