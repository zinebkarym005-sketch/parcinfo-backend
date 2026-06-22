package com.gestion.parc.controller;

import com.gestion.parc.entity.EtatMateriel;
import com.gestion.parc.entity.Materiel;
import com.gestion.parc.entity.StatutMateriel;
import com.gestion.parc.service.MaterielService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materiels")
public class MaterielController {

    @Autowired
    private MaterielService materielService;

    // GET /api/materiels
    @GetMapping
    public ResponseEntity<List<Materiel>> getAll() {
        return ResponseEntity.ok(materielService.getAll());
    }

    // GET /api/materiels/5
    @GetMapping("/{id}")
    public ResponseEntity<Materiel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(materielService.getById(id));
    }

    // GET /api/materiels/statut/DISPONIBLE
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Materiel>> getByStatut(@PathVariable StatutMateriel statut) {
        return ResponseEntity.ok(materielService.getByStatut(statut));
    }

    // POST /api/materiels  → Scénario 1 : Ajouter un équipement
    @PostMapping
    public ResponseEntity<Materiel> creer(@RequestBody Materiel materiel) {
        return ResponseEntity.ok(materielService.creer(materiel));
    }

    // PUT /api/materiels/5
    @PutMapping("/{id}")
    public ResponseEntity<Materiel> modifier(@PathVariable Long id, @RequestBody Materiel materiel) {
        return ResponseEntity.ok(materielService.modifier(id, materiel));
    }

    // DELETE /api/materiels/5
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        materielService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/materiels/recherche?marque=Dell&etat=BON
    // Tous les paramètres sont optionnels (point 6.9 : recherche multicritère)
    @GetMapping("/recherche")
    public ResponseEntity<List<Materiel>> recherche(
            @RequestParam(required = false) String codeInventaire,
            @RequestParam(required = false) String marque,
            @RequestParam(required = false) String modele,
            @RequestParam(required = false) Long categorieId,
            @RequestParam(required = false) EtatMateriel etat,
            @RequestParam(required = false) StatutMateriel statut) {

        List<Materiel> resultats = materielService.recherche(codeInventaire, marque, modele, categorieId, etat, statut);
        return ResponseEntity.ok(resultats);
    }
}