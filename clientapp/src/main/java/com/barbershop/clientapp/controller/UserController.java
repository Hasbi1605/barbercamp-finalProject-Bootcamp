package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.User;
import com.barbershop.clientapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
        List<User> users = userService.getAll();
        model.addAttribute("users", users);
        return "admin/users";
    }

    @PostMapping
    public String create(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        userService.create(user);
        redirectAttributes.addFlashAttribute("successMessage", "User added successfully!");
        return "redirect:/admin/users";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute User user, RedirectAttributes redirectAttributes) {
        userService.update(id, user);
        redirectAttributes.addFlashAttribute("successMessage", "User updated successfully!");
        return "redirect:/admin/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        userService.delete(id);
        redirectAttributes.addFlashAttribute("deleteMessage", "User deleted successfully!");
        return "redirect:/admin/users";
    }

}
