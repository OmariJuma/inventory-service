package com.omarjuma.inventory_service.model;

import jakarta.persistence.Entity;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InventoryRequestDto {
    private Long productId;
    private String sku;
    private int quantity;
    private int reservedQuantity;
}
