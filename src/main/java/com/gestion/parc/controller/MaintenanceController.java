package com.gestion.parc.controller;

import com.gestion.parc.entity.EtatMateriel;
import com.gestion.parc.entity.Maintenance;
import com.gestion.parc.entity.StatutMaintenance;
import com.gestion.parc.service.MaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    @Autowired
    private MaintenanceService maintenanceService;

    // GET /api/maintenances
    @GetMapping
    public ResponseEntity<List<Maintenance>> getAll() {
        return ResponseEntity.ok(maintenanceService.getAll());
    }

    // GET /api/maintenances/5
    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.getById(id));
    }

    // GET /api/maintenances/materiel/3
    @GetMapping("/materiel/{materielId}")
    public ResponseEntity<List<Maintenance>> getByMateriel(@PathVariable Long materielId) {
        return ResponseEntity.ok(maintenanceService.getByMateriel(materielId));
    }

    // GET /api/maintenances/statut/DECLAREE
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Maintenance>> getByStatut(@PathVariable StatutMaintenance statut) {
        return ResponseEntity.ok(maintenanceService.getByStatut(statut));
    }

    // POST /api/maintenances/declarer
    // Body JSON: { "materielId": 1, "declareParId": 2, "descriptionPanne": "Écran cassé" }
    @PostMapping("/declarer")
    public ResponseEntity<Maintenance> declarerPanne(@RequestBody Map<String, Object> body) {
        Long materielId = Long.valueOf(body.get("materielId").toString());
        Long declareParId = Long.valueOf(body.get("declareParId").toString());
        String description = body.get("descriptionPanne").toString();

        Maintenance maintenance = maintenanceService.declarerPanne(materielId, declareParId, description);
        return ResponseEntity.ok(maintenance);
    }

    // PUT /api/maintenances/5/assigner
    // Body JSON: { "technicienId": 3 }
    @PutMapping("/{id}/assigner")
    public ResponseEntity<Maintenance> assignerTechnicien(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Long technicienId = Long.valueOf(body.get("technicienId").toString());
        Maintenance maintenance = maintenanceService.assignerTechnicien(id, technicienId);
        return ResponseEntity.ok(maintenance);
    }

    // PUT /api/maintenances/5/cloturer
    // Body JSON: { "diagnostic": "Carte mère HS", "solution": "Remplacement", "etatFinal": "DEFECTUEUX" }
    @PutMapping("/{id}/cloturer")
    public ResponseEntity<Maintenance> cloturer(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        String diagnostic = body.get("diagnostic").toString();
        String solution = body.get("solution").toString();
        EtatMateriel etatFinal = EtatMateriel.valueOf(body.get("etatFinal").toString());

        Maintenance maintenance = maintenanceService.cloturerMaintenance(id, diagnostic, solution, etatFinal);
        return ResponseEntity.ok(maintenance);
    }
}