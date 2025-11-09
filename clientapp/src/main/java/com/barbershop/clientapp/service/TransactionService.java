package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.POSTransaction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class TransactionService {

    @Value("${api.base-url}/transactions/pos")
    private String url;

    private final RestTemplate restTemplate;

    public TransactionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<POSTransaction> getAll() {
        return List.of(restTemplate.getForObject(url, POSTransaction[].class));
    }

    public POSTransaction getById(Long id) {
        return restTemplate.getForObject(url + "/" + id, POSTransaction.class);
    }

    public POSTransaction create(POSTransaction transaction) {
        return restTemplate.postForObject(url, transaction, POSTransaction.class);
    }

    public POSTransaction update(Long id, POSTransaction transaction) {
        restTemplate.put(url + "/" + id, transaction);
        return getById(id);
    }

    public void delete(Long id) {
        restTemplate.delete(url + "/" + id);
    }
}
