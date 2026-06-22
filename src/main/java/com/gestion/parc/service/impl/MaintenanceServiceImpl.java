package com.gestion.parc.service.impl;

import com.gestion.parc.entity.*;
import com.gestion.parc.repository.MaintenanceRepository;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.service.MaintenanceService;
import com.gestion.parc.service.MouvementService;
import com.gestion.parc.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private MouvementService mouvementService;

    @Autowired
    private NotificationService notificationService;

    @Override
    public Maintenance declarerPanne(Long materielId, Long declareParId, String descriptionPanne) {
        Materiel materiel = materielRepository.findById(materielId)
                .orElseThrow(() -> new RuntimeException("Materiel non trouve"));

        Utilisateur declarePar = utilisateurRepository.findById(declareParId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouve"));

        materiel.setStatut(StatutMateriel.EN_MAINTENANCE);
        materielRepository.save(materiel);

        Maintenance maintenance = new Maintenance();
        maintenance.setMateriel(materiel);
        maintenance.setDeclarePar(declarePar);
        maintenance.setDescriptionPanne(descriptionPanne);
        maintenance.setDateDeclaration(LocalDate.now());
        maintenance.setStatut(StatutMaintenance.DECLAREE);

        Maintenance saved = maintenanceRepository.save(maintenance);

        String descriptionMouvement = "Panne declaree : " + descriptionPanne;
        mouvementService.enregistrer(materiel.getId(), declareParId, TypeAction.DECLARATION_PANNE, descriptionMouvement);

        // Notifie tous les techniciens qu'une nouvelle panne a ete declaree
        List<Utilisateur> techniciens = utilisateurRepository.findAll().stream()
                .filter(u -> u.getRole() != null && "TECHNICIEN".equals(u.getRole().getNom()))
                .toList();

        String messageNotif = "Nouvelle panne declaree sur : " + materiel.getMarque() + " " + materiel.getModele();
        for (Utilisateur technicien : techniciens) {
            notificationService.creer(technicien.getId(), materiel.getId(), TypeNotification.PANNE_DECLAREE, messageNotif);
        }

        return saved;
    }

    @Override
    public Maintenance assignerTechnicien(Long maintenanceId, Long technicienId) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
                .orElseThrow(() -> new RuntimeException("Maintenance non trouvee"));

        Utilisateur technicien = utilisateurRepository.findById(technicienId)
                .orElseThrow(() -> new RuntimeException("Technicien non trouve"));

        maintenance.setTechnicien(technicien);
        maintenance.setStatut(StatutMaintenance.EN_COURS);

        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance cloturerMaintenance(Long maintenanceId, String diagnostic, String solution, EtatMateriel etatFinal) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
                .orElseThrow(() -> new RuntimeException("Maintenance non trouvee"));

        maintenance.setDiagnostic(diagnostic);
        maintenance.setSolution(solution);
        maintenance.setEtatFinal(etatFinal);
        maintenance.setDateCloture(LocalDate.now());
        maintenance.setStatut(StatutMaintenance.CLOTUREE);

        Materiel materiel = maintenance.getMateriel();
        materiel.setEtat(etatFinal);

        if (etatFinal == EtatMateriel.DEFECTUEUX) {
            materiel.setStatut(StatutMateriel.HORS_SERVICE);
        } else {
            materiel.setStatut(StatutMateriel.DISPONIBLE);
        }
        materielRepository.save(materiel);

        Maintenance saved = maintenanceRepository.save(maintenance);

        Long technicienId = maintenance.getTechnicien() != null ? maintenance.getTechnicien().getId() : null;
        String descriptionMouvement = "Maintenance cloturee. Solution : " + solution;
        mouvementService.enregistrer(materiel.getId(), technicienId, TypeAction.CLOTURE_MAINTENANCE, descriptionMouvement);

        return saved;
    }

    @Override
    public Maintenance getById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance non trouvee"));
    }

    @Override
    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public List<Maintenance> getByMateriel(Long materielId) {
        return maintenanceRepository.findByMaterielId(materielId);
    }

    @Override
    public List<Maintenance> getByStatut(StatutMaintenance statut) {
        return maintenanceRepository.findByStatut(statut);
    }
}