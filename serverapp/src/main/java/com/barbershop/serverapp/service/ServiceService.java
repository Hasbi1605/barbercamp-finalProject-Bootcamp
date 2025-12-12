package com.barbershop.serverapp.service;

import com.barbershop.serverapp.model.ServiceEntity;
import com.barbershop.serverapp.repository.ServiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;

@Service
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public List<ServiceEntity> getAll() {
        return serviceRepository.findAll();
    }

    public ServiceEntity getById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id " + id));
    }

    public ServiceEntity save(ServiceEntity service) {
        return serviceRepository.save(service);
    }

    public void delete(Long id) {
        try {
            serviceRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Cannot delete service. It is being used by reservations or transactions.");
        }
    }
}
