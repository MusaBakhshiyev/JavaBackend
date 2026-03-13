package com.example.backendlearning.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private Long userId;       // FK to User (just a plain Long, no JPA magic)
    private LocalDateTime orderedAt;
    private String status;     // e.g. "PENDING", "SHIPPED", "DELIVERED"
}

