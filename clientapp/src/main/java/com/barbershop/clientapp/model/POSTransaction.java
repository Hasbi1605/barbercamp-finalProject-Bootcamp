package com.barbershop.clientapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class POSTransaction {
    private Long id;
    private String customerName;
    private String serviceName;
    private Long serviceId;
    private String kapsterName;
    private Long kapsterId;
    private BigDecimal totalPrice;
    private LocalDateTime date;
    private String status;
}
