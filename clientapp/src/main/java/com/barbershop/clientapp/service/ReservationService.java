package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.Reservation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ReservationService {

    @Value("${api.base-url}/reservation")
    private String url;

    private final RestTemplate restTemplate;

    public ReservationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Reservation> getAll() {
        ResponseEntity<List<Reservation>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Reservation>>() {}
        );
        return response.getBody();
    }

    public Reservation getById(Long id) {
        return restTemplate.getForObject(url + "/" + id, Reservation.class);
    }

    public Reservation create(Reservation reservation) {
        return restTemplate.postForObject(url, reservation, Reservation.class);
    }

    public void update(Long id, Reservation reservation) {
        restTemplate.put(url + "/" + id, reservation);
    }

    public void delete(Long id) {
        restTemplate.delete(url + "/" + id);
    }
    public void updateStatus(Long id, Reservation.Status status) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Reservation.Status> request = new HttpEntity<>(status, headers);

        restTemplate.exchange(
                url + "/" + id + "/status",
                HttpMethod.PUT,
                request,
                Reservation.class
        );
    }


}
