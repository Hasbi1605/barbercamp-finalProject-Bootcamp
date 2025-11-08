package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.ServiceEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ServiceService {

    @Value("${api.base-url}/services")
    private String url;

    private final RestTemplate restTemplate;

    public ServiceService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<ServiceEntity> getAll() {
        ResponseEntity<List<ServiceEntity>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ServiceEntity>>() {}
        );
        return response.getBody();
    }

    public ServiceEntity getById(Long id) {
        return restTemplate.getForObject(url + "/" + id, ServiceEntity.class);
    }

    public ServiceEntity create(ServiceEntity service) {
        return restTemplate.postForObject(url, service, ServiceEntity.class);
    }

    public void update(Long id, ServiceEntity service) {
        restTemplate.put(url + "/" + id, service);
    }

    public void delete(Long id) {
        restTemplate.delete(url + "/" + id);
    }
}
