package com.barbershop.clientapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private Long id;
    private String invoiceNo;
    private BigDecimal totalAmount;
    private String paymentMethod;
    private String createdBy;
    private LocalDateTime createdAt;
    private List<TransactionDetail> details;
}
