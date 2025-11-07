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

    @GetMapping("/price")
    public String showPricePage() {
        return "public/price";
    }

    @GetMapping("/team")
    public String showTeamPage() {
        return "public/team";
    }

    @GetMapping("/open")
    public String showOpenPage() {
        return "public/open";
    }
    
    @GetMapping("/testimonial")
    public String showTestimonialPage() {
        return "public/testimonial";
    }

    @GetMapping("/contact")
    public String showContactPage() {
        return "public/contact";
    }

    @GetMapping("/booking")
    public String showBookingPage() {
        return "public/booking";
    }

    @GetMapping("/admin")
    public String showAdminDashboard() {
        return "admin/index";
    }

      // HALAMAN ADMIN
    
    @GetMapping("/admin/buttons")
    public String showAdminButtons() {
        return "admin/buttons"; 
    }
    
    @GetMapping("/admin/cards")
    public String showAdminCards() {
        return "admin/cards"; 
    }

    @GetMapping("/admin/charts")
    public String showAdminCharts() {
        return "admin/charts"; 
    }

    @GetMapping("/admin/tables")
    public String showAdminTables() {
        return "admin/tables"; 
    }

    @GetMapping("/admin/login")
    public String showAdminLogin() {
        return "admin/login"; 
    }

    @GetMapping("/admin/register")
    public String showAdminRegister() {
        return "admin/register";
    }
    
    @GetMapping("/admin/forgot-password")
    public String showForgotPass() {
        return "admin/forgot-password";
    }
}