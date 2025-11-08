package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.ServiceEntity;
import com.barbershop.clientapp.service.ServiceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/services")
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    public String index(Model model) {
        // Ambil semua service dari backend dan kirim ke template
        model.addAttribute("services", serviceService.getAll());
        return "admin/services";
    }

    @PostMapping
    public String create(@ModelAttribute ServiceEntity service) {
        serviceService.create(service);
        return "redirect:/admin/services";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute ServiceEntity service) {
        serviceService.update(id, service);
        return "redirect:/admin/services";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        serviceService.delete(id);
        return "redirect:/admin/services";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ServiceEntity service = serviceService.getById(id);
        model.addAttribute("service", service);
        return "admin/detail-service";
    }
}
