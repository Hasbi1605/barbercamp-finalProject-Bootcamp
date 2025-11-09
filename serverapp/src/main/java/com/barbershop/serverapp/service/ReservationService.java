package com.barbershop.serverapp.service;

import com.barbershop.serverapp.model.Reservation;
import com.barbershop.serverapp.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    public Reservation getById(Long id) {
        Optional<Reservation> reservation = reservationRepository.findById(id);
        return reservation.orElseThrow(() -> new RuntimeException("Reservation not found with id " + id));
    }

    public Reservation save(Reservation reservation) {
        if (reservation.getReservationCode() == null || reservation.getReservationCode().isEmpty()) {
            reservation.setReservationCode(generateReservationCode());
        }
        return reservationRepository.save(reservation);
    }

    public void delete(Long id) {
        reservationRepository.deleteById(id);
    }

    private String generateReservationCode() {)
        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomPart = String.format("%04d", new Random().nextInt(10000));
        return "RSV-" + datePart + "-" + randomPart;
    }

}
