package com.barbershop.clientapp.service;

import com.barbershop.clientapp.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

class LoginRequest {
    private String email;
    private String password;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
    // (getter/setter)
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}

@Service
public class UserService {

    @Value("${api.base-url}/users")
    private String url;

    private final RestTemplate restTemplate;
    

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public User login(String email, String password) {
        LoginRequest request = new LoginRequest(email, password);
        try {
            User user = restTemplate.postForObject(url + "/login", request, User.class);
            return user;
        } catch (Exception e) {
            return null;
        }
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

    public User getById(Long id) {
        return restTemplate.getForObject(url + "/" + id, User.class);
    }

    public User create(User user) {
        return restTemplate.postForObject(url, user, User.class);
    }

    public void update(Long id, User user) {
        restTemplate.put(url + "/" + id, user);
    }

    public void delete(Long id) {
        restTemplate.delete(url + "/" + id);
    }
}