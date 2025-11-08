package com.barbershop.serverapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // biar Postman bisa kirim request tanpa CSRF token
                .authorizeHttpRequests(auth -> auth
                        // semua endpoint terbuka untuk sementara
                        .requestMatchers("/api/**").permitAll()
                        .anyRequest().permitAll())
                .httpBasic(httpBasic -> {
                }) // aktifkan basic auth (tapi nggak wajib)
                .formLogin(form -> form.disable()); // disable form login default

        return http.build();
    }
}
