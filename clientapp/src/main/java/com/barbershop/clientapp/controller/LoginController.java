package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.User;
import com.barbershop.clientapp.service.UserService; 
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    // Menampilkan halaman login
    @GetMapping("/login")
    public String showLoginPage() {
        return "public/login";
    }

    @PostMapping("/login")
    public String handleLogin(
            @RequestParam String email, 
            @RequestParam String password, 
            HttpSession session, 
            RedirectAttributes redirectAttributes) { 
        
        User user = userService.login(email, password); 
        
        if (user != null) {
            session.setAttribute("USER_ID", user.getId());
            session.setAttribute("USER_ROLE", user.getRole());
            session.setAttribute("USER_NAME", user.getFullName());
            
            return "redirect:/admin"; 
        } else {
            redirectAttributes.addFlashAttribute("error", "Email atau password salah!");
            return "redirect:/login";
        }
    }

    // Endpoint untuk logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login";
    }
}