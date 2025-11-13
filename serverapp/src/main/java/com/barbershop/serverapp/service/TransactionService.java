package com.barbershop.serverapp.service;

import com.barbershop.serverapp.model.POSTransaction;
import com.barbershop.serverapp.repository.POSTransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    private final POSTransactionRepository posTransactionRepository;

    public TransactionService(POSTransactionRepository posTransactionRepository) {
        this.posTransactionRepository = posTransactionRepository;
    }

    public List<POSTransaction> getAllPOS() {
        return posTransactionRepository.findAll();
    }

    public POSTransaction getByIdPOS(Long id) {
        return posTransactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("POS Transaction not found"));
    }

    public POSTransaction savePOS(POSTransaction transaction) {
        // Set default values if not provided
        if (transaction.getDate() == null) {
            transaction.setDate(java.time.LocalDateTime.now());
        }
        if (transaction.getStatus() == null || transaction.getStatus().isEmpty()) {
            transaction.setStatus("COMPLETED");
        }
        return posTransactionRepository.save(transaction);
    }

    public POSTransaction updatePOS(Long id, POSTransaction transaction) {
        POSTransaction existing = posTransactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("POS Transaction not found"));
        
        existing.setCustomerName(transaction.getCustomerName());
        existing.setServiceName(transaction.getServiceName());
        existing.setServiceId(transaction.getServiceId());
        existing.setKapsterName(transaction.getKapsterName());
        existing.setKapsterId(transaction.getKapsterId());
        existing.setTotalPrice(transaction.getTotalPrice());
        existing.setStatus(transaction.getStatus());
        
        return posTransactionRepository.save(existing);
    }

    public void deletePOS(Long id) {
        posTransactionRepository.deleteById(id);
    }
}
