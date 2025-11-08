package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.Kapster;
import com.barbershop.clientapp.service.KapsterService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
    public String create(@ModelAttribute Kapster kapster) {
        kapsterService.create(kapster);
        return "redirect:/admin/kapster";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Kapster kapster) {
        kapsterService.update(id, kapster);
        return "redirect:/admin/kapster";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        kapsterService.delete(id);
        return "redirect:/admin/kapster";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Kapster kapster = kapsterService.getById(id);
        model.addAttribute("kapster", kapster);
        return "admin/detail-kapster";
    }
}
