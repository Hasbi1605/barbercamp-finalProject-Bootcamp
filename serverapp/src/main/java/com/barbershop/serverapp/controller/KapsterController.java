package com.barbershop.serverapp.controller;

import com.barbershop.serverapp.model.Kapster;
import com.barbershop.serverapp.service.KapsterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kapsters")
@CrossOrigin(origins = "*")
public class KapsterController {

    private final KapsterService kapsterService;

    public KapsterController(KapsterService kapsterService) {
        this.kapsterService = kapsterService;
    }

    @GetMapping
    public List<Kapster> getAllKapsters() {
        return kapsterService.getAllKapsters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kapster> getKapsterById(@PathVariable Long id) {
        return kapsterService.getKapsterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Kapster createKapster(@RequestBody Kapster kapster) {
        return kapsterService.createKapster(kapster);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Kapster> updateKapster(@PathVariable Long id, @RequestBody Kapster kapster) {
        try {
            return ResponseEntity.ok(kapsterService.updateKapster(id, kapster));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKapster(@PathVariable Long id) {
        kapsterService.deleteKapster(id);
        return ResponseEntity.noContent().build();
    }
}
