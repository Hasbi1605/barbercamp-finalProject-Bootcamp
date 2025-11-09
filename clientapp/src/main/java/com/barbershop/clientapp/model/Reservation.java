package com.barbershop.clientapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    
    private Long id;
    private String reservationCode;
    private String phone;
    private Long serviceId; 
    private LocalDate reservationDate;
    private LocalTime reservationTime;
    private Status status;
    private String barberName;
    private String customerName;
    private String serviceName;

    public enum Status {
        PENDING,
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }
    
}