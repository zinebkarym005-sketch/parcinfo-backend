package com.gestion.parc.controller;

import com.gestion.parc.entity.Notification;
import com.gestion.parc.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // GET /api/notifications/utilisateur/2
    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Notification>> getByUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(notificationService.getByUtilisateur(utilisateurId));
    }

    // GET /api/notifications/utilisateur/2/non-lues
    @GetMapping("/utilisateur/{utilisateurId}/non-lues")
    public ResponseEntity<List<Notification>> getNonLues(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(notificationService.getNonLues(utilisateurId));
    }

    // GET /api/notifications/utilisateur/2/compteur
    @GetMapping("/utilisateur/{utilisateurId}/compteur")
    public ResponseEntity<Map<String, Long>> countNonLues(@PathVariable Long utilisateurId) {
        long count = notificationService.countNonLues(utilisateurId);
        return ResponseEntity.ok(Map.of("nonLues", count));
    }

    // PUT /api/notifications/5/lue
    @PutMapping("/{id}/lue")
    public ResponseEntity<Void> marquerCommeLue(@PathVariable Long id) {
        notificationService.marquerCommeLue(id);
        return ResponseEntity.ok().build();
    }

    // PUT /api/notifications/utilisateur/2/tout-lire
    @PutMapping("/utilisateur/{utilisateurId}/tout-lire")
    public ResponseEntity<Void> marquerToutesCommeLues(@PathVariable Long utilisateurId) {
        notificationService.marquerToutesCommeLues(utilisateurId);
        return ResponseEntity.ok().build();
    }
}