package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.POSTransaction;
import com.barbershop.clientapp.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public String create(@ModelAttribute POSTransaction transaction) {
        transactionService.create(transaction);
        return "redirect:/admin";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute POSTransaction transaction) {
        transactionService.update(id, transaction);
        return "redirect:/admin";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        transactionService.delete(id);
        return "redirect:/admin";
    }
}
