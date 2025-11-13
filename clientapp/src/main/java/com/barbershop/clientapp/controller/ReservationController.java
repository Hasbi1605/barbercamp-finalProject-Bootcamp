package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.Reservation;
import com.barbershop.clientapp.service.ReservationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public String index(Model model) {
        List<Reservation> reservations = reservationService.getAll();
        model.addAttribute("reservations", reservations);
        return "admin/reservations";
    }

    @PostMapping
    public String create(@ModelAttribute Reservation reservation) {
        reservationService.create(reservation);
        return "redirect:/admin/reservations";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Reservation reservation) {
        reservationService.update(id, reservation);
        return "redirect:/admin/reservations";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        reservationService.delete(id);
        return "redirect:/admin/reservations";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Reservation reservation = reservationService.getById(id);
        model.addAttribute("reservation", reservation);
        return "admin/detail-reservation";
    }
    @PostMapping("/accept/{id}")
    public String accept(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservationService.updateStatus(id, Reservation.Status.CONFIRMED);
        redirectAttributes.addFlashAttribute("successMessage", "Reservation has been successfully confirmed!");
        return "redirect:/admin/reservations";
    }

    @PostMapping("/decline/{id}")
    public String decline(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservationService.updateStatus(id, Reservation.Status.CANCELLED);
        redirectAttributes.addFlashAttribute("successMessage", "Reservation has been successfully canceled!");
        return "redirect:/admin/reservations";
    }

}
