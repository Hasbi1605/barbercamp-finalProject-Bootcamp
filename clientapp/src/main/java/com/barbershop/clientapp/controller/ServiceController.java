package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.ServiceEntity;
import com.barbershop.clientapp.service.ServiceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/services")
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("services", serviceService.getAll());
        return "admin/services";
    }

    @PostMapping
    public String create(@ModelAttribute ServiceEntity service, RedirectAttributes redirectAttributes) {
        serviceService.create(service);
        redirectAttributes.addFlashAttribute("successMessage", "Service added successfully!");
        return "redirect:/admin/services";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute ServiceEntity service, RedirectAttributes redirectAttributes) {
        serviceService.update(id, service);
        redirectAttributes.addFlashAttribute("successMessage", "Service updated successfully!");
        return "redirect:/admin/services";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            serviceService.delete(id);
            redirectAttributes.addFlashAttribute("deleteMessage", "Service deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menghapus layanan! Layanan ini mungkin masih digunakan oleh reservasi atau transaksi.");
        }
        return "redirect:/admin/services";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ServiceEntity service = serviceService.getById(id);
        model.addAttribute("service", service);
        return "admin/detail-service";
    }
}
