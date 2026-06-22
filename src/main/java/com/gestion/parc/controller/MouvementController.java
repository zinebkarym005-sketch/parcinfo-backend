package com.gestion.parc.controller;

import com.gestion.parc.entity.Mouvement;
import com.gestion.parc.service.MouvementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/mouvements")
public class MouvementController {

    @Autowired
    private MouvementService mouvementService;

    @GetMapping
    public ResponseEntity<List<Mouvement>> getAll() {
        return ResponseEntity.ok(mouvementService.getAll());
    }

    @GetMapping("/materiel/{materielId}")
    public ResponseEntity<List<Mouvement>> getByMateriel(@PathVariable Long materielId) {
        return ResponseEntity.ok(mouvementService.getByMateriel(materielId));
    }
}