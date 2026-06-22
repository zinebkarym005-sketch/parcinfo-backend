package com.gestion.parc.controller;

import com.gestion.parc.entity.DemandeMateriel;
import com.gestion.parc.service.DemandeMaterielService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/demandes")
public class DemandeMaterielController {

    @Autowired
    private DemandeMaterielService demandeMaterielService;

    // GET /api/demandes
    @GetMapping
    public ResponseEntity<List<DemandeMateriel>> getAll() {
        return ResponseEntity.ok(demandeMaterielService.getAll());
    }

    // GET /api/demandes/en-attente
    @GetMapping("/en-attente")
    public ResponseEntity<List<DemandeMateriel>> getEnAttente() {
        return ResponseEntity.ok(demandeMaterielService.getEnAttente());
    }

    // GET /api/demandes/demandeur/3
    @GetMapping("/demandeur/{demandeurId}")
    public ResponseEntity<List<DemandeMateriel>> getByDemandeur(@PathVariable Long demandeurId) {
        return ResponseEntity.ok(demandeMaterielService.getByDemandeur(demandeurId));
    }

    // POST /api/demandes
    // Body : { "materielId": 1, "motif": "Mon ordinateur est trop lent" }
    @PostMapping
    public ResponseEntity<DemandeMateriel> creer(@RequestBody Map<String, Object> body, Authentication authentication) {
        Long materielId = Long.valueOf(body.get("materielId").toString());
        String motif = body.get("motif") != null ? body.get("motif").toString() : null;

        // Recupere l'id du demandeur a partir de son token (email -> id)
        Long demandeurId = Long.valueOf(body.get("demandeurId").toString());

        DemandeMateriel demande = demandeMaterielService.creerDemande(materielId, demandeurId, motif);
        return ResponseEntity.ok(demande);
    }

    // PUT /api/demandes/5/valider
    // Body : { "traiteParId": 1, "salleId": null, "serviceId": null }
    @PutMapping("/{id}/valider")
    public ResponseEntity<DemandeMateriel> valider(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Long traiteParId = Long.valueOf(body.get("traiteParId").toString());
        Long salleId = body.get("salleId") != null ? Long.valueOf(body.get("salleId").toString()) : null;
        Long serviceId = body.get("serviceId") != null ? Long.valueOf(body.get("serviceId").toString()) : null;

        DemandeMateriel demande = demandeMaterielService.valider(id, traiteParId, salleId, serviceId);
        return ResponseEntity.ok(demande);
    }

    // PUT /api/demandes/5/refuser
    // Body : { "traiteParId": 1, "commentaireRefus": "Stock reserve a un autre service" }
    @PutMapping("/{id}/refuser")
    public ResponseEntity<DemandeMateriel> refuser(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Long traiteParId = Long.valueOf(body.get("traiteParId").toString());
        String commentaire = body.get("commentaireRefus") != null ? body.get("commentaireRefus").toString() : null;

        DemandeMateriel demande = demandeMaterielService.refuser(id, traiteParId, commentaire);
        return ResponseEntity.ok(demande);
    }
}