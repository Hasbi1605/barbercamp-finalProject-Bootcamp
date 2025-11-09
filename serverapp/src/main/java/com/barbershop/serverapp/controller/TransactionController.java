package com.barbershop.serverapp.controller;

import com.barbershop.serverapp.model.POSTransaction;
import com.barbershop.serverapp.service.TransactionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/pos")
    public List<POSTransaction> getAllPOS() {
        return transactionService.getAllPOS();
    }

    @GetMapping("/pos/{id}")
    public POSTransaction getByIdPOS(@PathVariable Long id) {
        return transactionService.getByIdPOS(id);
    }

    @PostMapping("/pos")
    public POSTransaction createPOS(@RequestBody POSTransaction transaction) {
        return transactionService.savePOS(transaction);
    }

    @PutMapping("/pos/{id}")
    public POSTransaction updatePOS(@PathVariable Long id, @RequestBody POSTransaction transaction) {
        return transactionService.updatePOS(id, transaction);
    }

    @DeleteMapping("/pos/{id}")
    public void deletePOS(@PathVariable Long id) {
        transactionService.deletePOS(id);
    }
}
