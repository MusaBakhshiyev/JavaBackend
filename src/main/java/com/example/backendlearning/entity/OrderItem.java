package com.example.backendlearning.entity;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class OrderItem {
    private Long id;
    private Long orderId;      // FK to Order
    private Long productId;    // FK to Product
    private int quantity;
    private BigDecimal unitPrice;
}
