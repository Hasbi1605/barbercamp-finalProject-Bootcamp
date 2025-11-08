package com.barbershop.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // HALAMAN PUBLIK
    
    @GetMapping("/")
    public String showPublicHomePage() {
        return "public/index";
    }

    @GetMapping("/about")
    public String showAboutPage() {
        return "public/about";
    }

    @GetMapping("/service")
    public String showServicePage() {
        return "public/service";
    }

    @GetMapping("/contact")
    public String showContactPage() {
        return "public/contact";
    }

    @GetMapping("/booking")
    public String showBookingPage() {
        return "public/booking";
    }
    
    @GetMapping("/login")
    public String showLoginPage() {
        return "public/login";
    }

  // HALAMAN ADMIN

    @GetMapping("/admin")
    public String showPOS() {
        return "admin/index";
    }

    @GetMapping("/admin/reservations")
    public String showReservations() {
        return "admin/reservations"; 
    }

    @GetMapping("/admin/services")
    public String showServices() {
        return "admin/services"; 
    }

    @GetMapping("/admin/login")
    public String showAdminLogin() {
        return "admin/login"; 
    }

    @GetMapping("/admin/public")
    public String showPublicPage () {
        return "public/index";
    }

    @GetMapping("/admin/kapster")
    public String showKapster () {
        return "admin/kapster";
    }

    @GetMapping("/admin/users")
    public String showUser() {
        return"admin/users";
    }
}