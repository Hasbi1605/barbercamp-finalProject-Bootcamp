package com.barbershop.clientapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Kapster {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String status;
}
