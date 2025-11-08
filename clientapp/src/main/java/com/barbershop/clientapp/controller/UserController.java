package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.User;
import com.barbershop.clientapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("users", userService.getAll());
        return "admin/users";
    }

//    @GetMapping("/create")
//    public String createForm(Model model) {
//        List<Region> regions = regionService.getAll();
//        model.addAttribute("country", new Country());
//        model.addAttribute("regions", regions);
//        model.addAttribute("isEdit", false);
//        return "country/create-country";
//    }
//
//    @PostMapping
//    public String create(@ModelAttribute Country country) {
//        countryService.create(country);
//        return "redirect:/country";
//    }
//
//    @GetMapping("/edit/{id}")
//    public String editForm(@PathVariable Long id, Model model) {
//        Country country = countryService.getById(id);
//        if (country == null) {
//            return "redirect:/country";
//        }
//        List<Region> regions = regionService.getAll();
//        model.addAttribute("country", country);
//        model.addAttribute("regions", regions);
//        model.addAttribute("isEdit", true);
//        return "country/create-country";
//    }
//
//    @PostMapping("/update/{id}")
//    public String update(@PathVariable Long id, @ModelAttribute Country country) {
//        countryService.update(id, country);
//        return "redirect:/country";
//    }
//
//    @GetMapping("/delete/{id}")
//    public String delete(@PathVariable Long id) {
//        countryService.delete(id);
//        return "redirect:/country";
//    }
//
//    @GetMapping("/detail/{id}")
//    public String detail(@PathVariable Long id, Model model) {
//        var country = countryService.getById(id);
//        model.addAttribute("country", country);
//        return "country/detail-country";
//    }
}
