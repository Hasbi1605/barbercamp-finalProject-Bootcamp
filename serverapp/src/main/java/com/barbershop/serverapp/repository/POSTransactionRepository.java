package com.barbershop.serverapp.repository;

import com.barbershop.serverapp.model.POSTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface POSTransactionRepository extends JpaRepository<POSTransaction, Long> {
}
