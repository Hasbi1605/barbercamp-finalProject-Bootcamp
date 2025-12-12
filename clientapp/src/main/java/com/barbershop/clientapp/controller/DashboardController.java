package com.barbershop.clientapp.controller;

import com.barbershop.clientapp.model.Kapster;
import com.barbershop.clientapp.model.POSTransaction;
import com.barbershop.clientapp.model.Reservation;
import com.barbershop.clientapp.model.ServiceEntity;
import com.barbershop.clientapp.service.KapsterService;
import com.barbershop.clientapp.service.ReservationService;
import com.barbershop.clientapp.service.ServiceService;
import com.barbershop.clientapp.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@AllArgsConstructor
@RequestMapping("/admin/dashboard")
public class DashboardController {

    private final TransactionService transactionService;
    private final ReservationService reservationService;
    private final KapsterService kapsterService;
    private final ServiceService serviceService;

    @GetMapping
    public String index(Model model) {
        // Get all data
        List<POSTransaction> transactions = transactionService.getAll();
        List<Reservation> reservations = reservationService.getAll();
        List<Kapster> kapsters = kapsterService.getAll();
        List<ServiceEntity> services = serviceService.getAll();

        // Calculate statistics
        // 1. Total Revenue
        BigDecimal totalRevenue = transactions.stream()
                .filter(t -> "COMPLETED".equals(t.getStatus()))
                .map(POSTransaction::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 2. Today's Revenue
        LocalDate today = LocalDate.now();
        BigDecimal todayRevenue = transactions.stream()
                .filter(t -> "COMPLETED".equals(t.getStatus()))
                .filter(t -> t.getDate() != null && t.getDate().toLocalDate().equals(today))
                .map(POSTransaction::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 3. Total Transactions
        long totalTransactions = transactions.size();
        long completedTransactions = transactions.stream()
                .filter(t -> "COMPLETED".equals(t.getStatus()))
                .count();

        // 4. Reservation Statistics
        long totalReservations = reservations.size();
        long pendingReservations = reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.PENDING)
                .count();
        long confirmedReservations = reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.CONFIRMED)
                .count();
        long cancelledReservations = reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.CANCELLED)
                .count();

        // 5. Kapster Performance (transactions count per kapster)
        Map<String, Long> kapsterPerformance = transactions.stream()
                .filter(t -> t.getKapsterName() != null)
                .collect(Collectors.groupingBy(POSTransaction::getKapsterName, Collectors.counting()));

        // 6. Popular Services
        Map<String, Long> servicePopularity = transactions.stream()
                .filter(t -> t.getServiceName() != null)
                .collect(Collectors.groupingBy(POSTransaction::getServiceName, Collectors.counting()));

        // 7. Monthly Revenue (last 6 months)
        Map<String, BigDecimal> monthlyRevenue = new HashMap<>();
        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);
        transactions.stream()
                .filter(t -> "COMPLETED".equals(t.getStatus()))
                .filter(t -> t.getDate() != null && t.getDate().isAfter(sixMonthsAgo))
                .forEach(t -> {
                    String monthKey = t.getDate().getYear() + "-" + String.format("%02d", t.getDate().getMonthValue());
                    monthlyRevenue.merge(monthKey, t.getTotalPrice(), BigDecimal::add);
                });

        // Add to model
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("todayRevenue", todayRevenue);
        model.addAttribute("totalTransactions", totalTransactions);
        model.addAttribute("completedTransactions", completedTransactions);
        model.addAttribute("totalReservations", totalReservations);
        model.addAttribute("pendingReservations", pendingReservations);
        model.addAttribute("confirmedReservations", confirmedReservations);
        model.addAttribute("cancelledReservations", cancelledReservations);
        model.addAttribute("totalKapsters", kapsters.size());
        model.addAttribute("totalServices", services.size());
        model.addAttribute("kapsterPerformance", kapsterPerformance);
        model.addAttribute("servicePopularity", servicePopularity);
        model.addAttribute("monthlyRevenue", monthlyRevenue);

        // Recent transactions (last 5 COMPLETED only)
        List<POSTransaction> recentTransactions = transactions.stream()
                .filter(t -> "COMPLETED".equals(t.getStatus()))
                .sorted((t1, t2) -> {
                    if (t1.getDate() == null) return 1;
                    if (t2.getDate() == null) return -1;
                    return t2.getDate().compareTo(t1.getDate());
                })
                .limit(5)
                .collect(Collectors.toList());
        model.addAttribute("recentTransactions", recentTransactions);

        // Upcoming reservations (next 5 PENDING only)
        List<Reservation> upcomingReservations = reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.PENDING)
                .filter(r -> r.getReservationDate() != null && !r.getReservationDate().isBefore(today))
                .sorted((r1, r2) -> r1.getReservationDate().compareTo(r2.getReservationDate()))
                .limit(5)
                .collect(Collectors.toList());
        model.addAttribute("upcomingReservations", upcomingReservations);

        return "admin/dashboard";
    }
}
