package com.barbershop.serverapp.service;

import com.barbershop.serverapp.model.Kapster;
import com.barbershop.serverapp.repository.KapsterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KapsterService {

    private final KapsterRepository kapsterRepository;

    public KapsterService(KapsterRepository kapsterRepository) {
        this.kapsterRepository = kapsterRepository;
    }

    public List<Kapster> getAllKapsters() {
        return kapsterRepository.findAll();
    }

    public Optional<Kapster> getKapsterById(Long id) {
        return kapsterRepository.findById(id);
    }

    public Kapster createKapster(Kapster kapster) {
        return kapsterRepository.save(kapster);
    }

    public Kapster updateKapster(Long id, Kapster updated) {
        return kapsterRepository.findById(id).map(k -> {
            k.setName(updated.getName());
            k.setPhone(updated.getPhone());
            k.setEmail(updated.getEmail());
            k.setStatus(updated.getStatus());
            return kapsterRepository.save(k);
        }).orElseThrow(() -> new RuntimeException("Kapster not found"));
    }

    public void deleteKapster(Long id) {
        kapsterRepository.deleteById(id);
    }
}
