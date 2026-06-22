package com.gestion.parc.controller;

import com.gestion.parc.entity.Salle;
import com.gestion.parc.service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
public class SalleController {

    @Autowired
    private SalleService salleService;

    @GetMapping
    public ResponseEntity<List<Salle>> getAll() {
        return ResponseEntity.ok(salleService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Salle> getById(@PathVariable Long id) {
        return ResponseEntity.ok(salleService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Salle> creer(@RequestBody Salle salle) {
        return ResponseEntity.ok(salleService.creer(salle));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Salle> modifier(@PathVariable Long id, @RequestBody Salle salle) {
        return ResponseEntity.ok(salleService.modifier(id, salle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        salleService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}