package com.gestion.parc.service.impl;

import com.gestion.parc.entity.*;
import com.gestion.parc.repository.DemandeMaterielRepository;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.service.AffectationService;
import com.gestion.parc.service.DemandeMaterielService;
import com.gestion.parc.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DemandeMaterielServiceImpl implements DemandeMaterielService {

    @Autowired
    private DemandeMaterielRepository demandeMaterielRepository;

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private AffectationService affectationService;

    @Autowired
    private NotificationService notificationService;

    @Override
    public DemandeMateriel creerDemande(Long materielId, Long demandeurId, String motif) {
        Materiel materiel = materielRepository.findById(materielId)
                .orElseThrow(() -> new RuntimeException("Materiel non trouve"));

        if (materiel.getStatut() != StatutMateriel.DISPONIBLE) {
            throw new RuntimeException("Ce materiel n'est plus disponible");
        }

        Utilisateur demandeur = utilisateurRepository.findById(demandeurId)
                .orElseThrow(() -> new RuntimeException("Demandeur non trouve"));

        DemandeMateriel demande = new DemandeMateriel();
        demande.setMateriel(materiel);
        demande.setDemandeur(demandeur);
        demande.setMotif(motif);
        demande.setStatut(StatutDemande.EN_ATTENTE);

        DemandeMateriel saved = demandeMaterielRepository.save(demande);

        // Notifie tous les ADMIN et GESTIONNAIRE qu'une nouvelle demande existe
        List<Utilisateur> responsables = utilisateurRepository.findAll().stream()
                .filter(u -> u.getRole() != null &&
                        ("ADMIN".equals(u.getRole().getNom()) || "GESTIONNAIRE".equals(u.getRole().getNom())))
                .toList();

        String message = "Nouvelle demande de materiel : " + materiel.getMarque() + " " + materiel.getModele()
                + " par " + demandeur.getNom() + " " + demandeur.getPrenom();

        for (Utilisateur responsable : responsables) {
            notificationService.creer(responsable.getId(), materiel.getId(), TypeNotification.NOUVELLE_AFFECTATION, message);
        }

        return saved;
    }

    @Override
    public DemandeMateriel valider(Long demandeId, Long traiteParId, Long salleId, Long serviceId) {
        DemandeMateriel demande = demandeMaterielRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande non trouvee"));

        if (demande.getStatut() != StatutDemande.EN_ATTENTE) {
            throw new RuntimeException("Cette demande a deja ete traitee");
        }

        // Declenche l'affectation reelle via le service existant
        affectationService.affecter(
                demande.getMateriel().getId(),
                demande.getDemandeur().getId(),
                traiteParId,
                serviceId,
                salleId,
                LocalDate.now()
        );

        demande.setStatut(StatutDemande.VALIDEE);
        demande.setDateTraitement(LocalDateTime.now());

        Utilisateur traitePar = utilisateurRepository.findById(traiteParId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouve"));
        demande.setTraitePar(traitePar);

        return demandeMaterielRepository.save(demande);
    }

    @Override
    public DemandeMateriel refuser(Long demandeId, Long traiteParId, String commentaireRefus) {
        DemandeMateriel demande = demandeMaterielRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande non trouvee"));

        if (demande.getStatut() != StatutDemande.EN_ATTENTE) {
            throw new RuntimeException("Cette demande a deja ete traitee");
        }

        demande.setStatut(StatutDemande.REFUSEE);
        demande.setCommentaireRefus(commentaireRefus);
        demande.setDateTraitement(LocalDateTime.now());

        Utilisateur traitePar = utilisateurRepository.findById(traiteParId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouve"));
        demande.setTraitePar(traitePar);

        return demandeMaterielRepository.save(demande);
    }

    @Override
    public List<DemandeMateriel> getByDemandeur(Long demandeurId) {
        return demandeMaterielRepository.findByDemandeurIdOrderByDateDemandeDesc(demandeurId);
    }

    @Override
    public List<DemandeMateriel> getEnAttente() {
        return demandeMaterielRepository.findByStatutOrderByDateDemandeDesc(StatutDemande.EN_ATTENTE);
    }

    @Override
    public List<DemandeMateriel> getAll() {
        return demandeMaterielRepository.findAllByOrderByDateDemandeDesc();
    }
}