package com.barbershop.serverapp.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pos_transactions")
public class POSTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "service_name", nullable = false)
    private String serviceName;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "kapster_name", nullable = false)
    private String kapsterName;

    @Column(name = "kapster_id")
    private Long kapsterId;

    @Column(name = "total_price", nullable = false)
    private BigDecimal totalPrice;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "status", nullable = false)
    private String status;

    public POSTransaction() {
        this.date = LocalDateTime.now();
        this.status = "COMPLETED";
    }

    public POSTransaction(String customerName, String serviceName, Long serviceId,String kapsterName, Long kapsterId, BigDecimal totalPrice, String status) {
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.serviceId = serviceId;
        this.kapsterName = kapsterName;
        this.kapsterId = kapsterId;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public String getKapsterName() { return kapsterName; }
    public void setKapsterName(String kapsterName) { this.kapsterName = kapsterName; }

    public Long getKapsterId() { return kapsterId; }
    public void setKapsterId(Long kapsterId) { this.kapsterId = kapsterId; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
