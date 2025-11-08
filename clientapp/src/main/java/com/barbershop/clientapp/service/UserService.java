package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class UserService {

    @Value("${api.base-url}/users")
    private String url;

    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<User> getAll() {
        ResponseEntity<List<User>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<User>>() {}
        );
        return response.getBody();
    }

//    public User getById(Long id) {
//        return restTemplate.getForObject(url + "/" + id, User.class);
//    }
//
//    public User create(User user) {
//        return restTemplate.postForObject(url, user, User.class);
//    }
//
//    public void update(Long id, User user) {
//        restTemplate.put(url + "/" + id, user);
//    }
//
//    public void delete(Long id) {
//        restTemplate.delete(url + "/" + id);
//    }
}
