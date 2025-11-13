package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.User;
import com.barbershop.clientapp.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/profile")
public class ProfileController {

    private final UserService userService;
    
    @GetMapping
    public String showProfilePage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("USER_ID"); 

        User user = userService.getById(userId);
    
        model.addAttribute("user", user);
        
        return "admin/profile";
    }
}