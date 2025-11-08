package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.Kapster;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class KapsterService {

    @Value("${api.base-url}/kapsters")
    private String url;

    private final RestTemplate restTemplate;

    public KapsterService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Kapster> getAll() {
        return List.of(restTemplate.getForObject(url, Kapster[].class));
    }

    public Kapster getById(Long id) {
        return restTemplate.getForObject(url + "/" + id, Kapster.class);
    }

    public Kapster create(Kapster kapster) {
        return restTemplate.postForObject(url, kapster, Kapster.class);
    }

    public void update(Long id, Kapster kapster) {
        restTemplate.put(url + "/" + id, kapster);
    }

    public void delete(Long id) {
        restTemplate.delete(url + "/" + id);
    }
}
