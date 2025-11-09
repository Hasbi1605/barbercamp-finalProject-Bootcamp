package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.service.ServiceService;
import com.barbershop.clientapp.service.KapsterService;
import com.barbershop.clientapp.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private KapsterService kapsterService;
    
    @Autowired
    private TransactionService transactionService;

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

    // @GetMapping("/booking")
    // public String showBookingPage() {
    //     return "public/booking";
    // }
    
    // @GetMapping("/login")
    // public String showLoginPage() {
    //     return "public/login";
    // }

  // HALAMAN ADMIN

    @GetMapping("/admin")
    public String showPOS(Model model) {
        model.addAttribute("services", serviceService.getAll());
        model.addAttribute("kapsters", kapsterService.getAll());
        model.addAttribute("transactions", transactionService.getAll());
        return "admin/index";
    }

    // @GetMapping("/admin/login")
    // public String showAdminLogin() {
    //     return "admin/login"; 
    // }

    @GetMapping("/admin/public")
    public String showPublicPage () {
        return "public/index";
    }

}