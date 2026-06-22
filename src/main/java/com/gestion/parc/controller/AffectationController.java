package com.gestion.parc.controller;

import com.gestion.parc.entity.Affectation;
import com.gestion.parc.entity.EtatMateriel;
import com.gestion.parc.service.AffectationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/affectations")
public class AffectationController {

    @Autowired
    private AffectationService affectationService;

    // GET /api/affectations
    @GetMapping
    public ResponseEntity<List<Affectation>> getAll() {
        return ResponseEntity.ok(affectationService.getAll());
    }

    // GET /api/affectations/5
    @GetMapping("/{id}")
    public ResponseEntity<Affectation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(affectationService.getById(id));
    }

    // GET /api/affectations/en-cours
    @GetMapping("/en-cours")
    public ResponseEntity<List<Affectation>> getEnCours() {
        return ResponseEntity.ok(affectationService.getEnCours());
    }

    // GET /api/affectations/materiel/3
    @GetMapping("/materiel/{materielId}")
    public ResponseEntity<List<Affectation>> getByMateriel(@PathVariable Long materielId) {
        return ResponseEntity.ok(affectationService.getByMateriel(materielId));
    }

    // GET /api/affectations/beneficiaire/2
    @GetMapping("/beneficiaire/{beneficiaireId}")
    public ResponseEntity<List<Affectation>> getByBeneficiaire(@PathVariable Long beneficiaireId) {
        return ResponseEntity.ok(affectationService.getByBeneficiaire(beneficiaireId));
    }

    // POST /api/affectations/affecter
    // Body JSON: { "materielId": 1, "beneficiaireId": 2, "responsableId": 1, "serviceId": null, "salleId": null, "dateAffectation": "2026-06-17" }
    @PostMapping("/affecter")
    public ResponseEntity<Affectation> affecter(@RequestBody Map<String, Object> body) {
        Long materielId = Long.valueOf(body.get("materielId").toString());
        Long beneficiaireId = Long.valueOf(body.get("beneficiaireId").toString());
        Long responsableId = Long.valueOf(body.get("responsableId").toString());

        Long serviceId = body.get("serviceId") != null ? Long.valueOf(body.get("serviceId").toString()) : null;
        Long salleId = body.get("salleId") != null ? Long.valueOf(body.get("salleId").toString()) : null;

        LocalDate dateAffectation = body.get("dateAffectation") != null
                ? LocalDate.parse(body.get("dateAffectation").toString())
                : LocalDate.now();

        Affectation affectation = affectationService.affecter(
                materielId, beneficiaireId, responsableId, serviceId, salleId, dateAffectation);

        return ResponseEntity.ok(affectation);
    }

    // PUT /api/affectations/5/restituer
    // Body JSON: { "etatRetour": "BON", "observations": "Rendu en bon état" }
    @PutMapping("/{id}/restituer")
    public ResponseEntity<Affectation> restituer(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        EtatMateriel etatRetour = EtatMateriel.valueOf(body.get("etatRetour").toString());
        String observations = body.get("observations") != null ? body.get("observations").toString() : null;

        Affectation affectation = affectationService.restituer(id, etatRetour, observations);
        return ResponseEntity.ok(affectation);
    }
}