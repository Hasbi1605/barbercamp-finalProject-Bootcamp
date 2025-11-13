package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.Kapster;
import com.barbershop.clientapp.service.KapsterService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/kapster")
public class KapsterController {

    private final KapsterService kapsterService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("kapsters", kapsterService.getAll());
        return "admin/kapster";
    }

    @PostMapping
    public String create(@ModelAttribute Kapster kapster, RedirectAttributes redirectAttributes) {
        kapsterService.create(kapster);
        redirectAttributes.addFlashAttribute("successMessage", "Kapster added successfully!");
        return "redirect:/admin/kapster";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Kapster kapster,
                         RedirectAttributes redirectAttributes) {
        kapsterService.update(id, kapster);
        redirectAttributes.addFlashAttribute("successMessage", "Kapster updated successfully!");
        return "redirect:/admin/kapster";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        kapsterService.delete(id);
        redirectAttributes.addFlashAttribute("deleteMessage", "Kapster deleted successfully!");
        return "redirect:/admin/kapster";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Kapster kapster = kapsterService.getById(id);
        model.addAttribute("kapster", kapster);
        return "admin/detail-kapster";
    }
}