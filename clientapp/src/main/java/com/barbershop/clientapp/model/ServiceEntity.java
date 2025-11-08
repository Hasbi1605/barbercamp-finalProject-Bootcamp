package com.barbershop.clientapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceEntity {
    private Long id;
    private String code;
    private String name;
    private String description;
    private Integer durationMinutes;
    private Double price;
    private Long categoryId;
    private LocalDateTime createdAt;
}
