package com.gestion.parc.controller;

import com.gestion.parc.entity.ServiceDepartement;
import com.gestion.parc.service.ServiceDepartementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceDepartementController {

    @Autowired
    private ServiceDepartementService serviceDepartementService;

    @GetMapping
    public ResponseEntity<List<ServiceDepartement>> getAll() {
        return ResponseEntity.ok(serviceDepartementService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceDepartement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceDepartementService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ServiceDepartement> creer(@RequestBody ServiceDepartement service) {
        return ResponseEntity.ok(serviceDepartementService.creer(service));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceDepartement> modifier(@PathVariable Long id, @RequestBody ServiceDepartement service) {
        return ResponseEntity.ok(serviceDepartementService.modifier(id, service));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        serviceDepartementService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}