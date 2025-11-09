package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.Reservation;
import com.barbershop.clientapp.model.ServiceEntity;
import com.barbershop.clientapp.model.Kapster;
import com.barbershop.clientapp.service.ServiceService;
import com.barbershop.clientapp.service.KapsterService;
import com.barbershop.clientapp.service.ReservationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PublicBookingController {

    @Autowired
    private ReservationService reservationService;
    @Autowired
    private ServiceService serviceService;
    @Autowired
    private KapsterService kapsterService;

    @GetMapping("/booking")
    public String showBookingForm(Model model) {
        model.addAttribute("services", serviceService.getAll());
        model.addAttribute("kapsters", kapsterService.getAll());
        model.addAttribute("reservation", new Reservation());
        return "public/booking"; 
    }

    @PostMapping("/booking")
    public String createBooking(@ModelAttribute Reservation reservation, 
                                Model model,
                                org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        
        try {
            reservation.setStatus(Reservation.Status.PENDING);
            
            if (reservation.getServiceId() != null) {
                ServiceEntity service = serviceService.getById(reservation.getServiceId());
                if (service != null) {
                    reservation.setServiceName(service.getName());
                }
            }
            
            Reservation savedReservation = reservationService.create(reservation);
            
            redirectAttributes.addFlashAttribute("successMessage", 
                "Booking berhasil! Kode reservasi Anda: " + 
                (savedReservation.getReservationCode() != null ? savedReservation.getReservationCode() : ""));
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Booking gagal! " + e.getMessage());
        }
        
        return "redirect:/booking"; 
    }

    @GetMapping("/booking/success")
    public String showSuccessPage() {
        return "redirect:/booking";
    }
}