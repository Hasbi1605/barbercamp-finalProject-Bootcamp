package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.POSTransaction;
import com.barbershop.clientapp.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public String create(@ModelAttribute POSTransaction transaction, RedirectAttributes redirectAttributes) {
        transactionService.create(transaction);
        redirectAttributes.addFlashAttribute("successMessage", "Transaction added successfully!");
        return "redirect:/admin";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute POSTransaction transaction, RedirectAttributes redirectAttributes) {
        transactionService.update(id, transaction);
        redirectAttributes.addFlashAttribute("successMessage", "Transaction updated successfully!");
        return "redirect:/admin";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        transactionService.delete(id);
        redirectAttributes.addFlashAttribute("deleteMessage", "Transaction deleted successfully!");
        return "redirect:/admin";
    }
}
