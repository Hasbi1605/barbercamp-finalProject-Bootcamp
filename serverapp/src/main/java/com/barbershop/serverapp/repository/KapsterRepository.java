package com.barbershop.serverapp.repository;

import com.barbershop.serverapp.model.Kapster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KapsterRepository extends JpaRepository<Kapster, Long> {
}
