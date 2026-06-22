package com.gestion.parc.controller;

import com.gestion.parc.entity.Avis;
import com.gestion.parc.service.AvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/avis")
public class AvisController {

    @Autowired
    private AvisService avisService;

    @GetMapping
    public ResponseEntity<List<Avis>> getAll() {
        return ResponseEntity.ok(avisService.getAll());
    }

    @GetMapping("/materiel/{materielId}")
    public ResponseEntity<List<Avis>> getByMateriel(@PathVariable Long materielId) {
        return ResponseEntity.ok(avisService.getByMateriel(materielId));
    }

    @GetMapping("/materiel/{materielId}/moyenne")
    public ResponseEntity<Map<String, Object>> getMoyenne(@PathVariable Long materielId) {
        return ResponseEntity.ok(avisService.getMoyenneParMateriel(materielId));
    }

    // POST /api/avis
    // Body : { "affectationId": 1, "note": 4, "commentaire": "Bon materiel" }
    @PostMapping
    public ResponseEntity<Avis> creer(@RequestBody Map<String, Object> body, Authentication authentication) {
        Long affectationId = Long.valueOf(body.get("affectationId").toString());
        int note = Integer.parseInt(body.get("note").toString());
        String commentaire = body.get("commentaire") != null ? body.get("commentaire").toString() : null;

        // L'email de l'utilisateur connecte (extrait depuis son token JWT)
        String emailConnecte = authentication.getName();

        Avis avis = avisService.creer(affectationId, note, commentaire, emailConnecte);
        return ResponseEntity.ok(avis);
    }
}