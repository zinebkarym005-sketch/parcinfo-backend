package com.gestion.parc.controller;

import com.gestion.parc.entity.Utilisateur;
import com.gestion.parc.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    // GET /api/utilisateurs
    @GetMapping
    public ResponseEntity<List<Utilisateur>> getAll() {
        return ResponseEntity.ok(utilisateurService.getAll());
    }

    // GET /api/utilisateurs/5
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getById(id));
    }

    // GET /api/utilisateurs/email/sara.alami@parc.ma
    @GetMapping("/email/{email}")
    public ResponseEntity<Utilisateur> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(utilisateurService.getByEmail(email));
    }

    // POST /api/utilisateurs
    // Body JSON: { "nom": "...", "prenom": "...", "email": "...", "motDePasse": "...", "role": { "id": 1 } }
    @PostMapping
    public ResponseEntity<Utilisateur> creer(@RequestBody Utilisateur utilisateur) {
        Utilisateur cree = utilisateurService.creer(utilisateur);
        return ResponseEntity.ok(cree);
    }

    // PUT /api/utilisateurs/5
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> modifier(@PathVariable Long id, @RequestBody Utilisateur utilisateur) {
        return ResponseEntity.ok(utilisateurService.modifier(id, utilisateur));
    }

    // PATCH /api/utilisateurs/5/activer
    // Body JSON: { "actif": false }
    @PatchMapping("/{id}/activer")
    public ResponseEntity<Void> activerDesactiver(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        utilisateurService.activerDesactiver(id, body.get("actif"));
        return ResponseEntity.ok().build();
    }
}