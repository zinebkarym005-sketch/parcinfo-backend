package com.gestion.parc.service.impl;

import com.gestion.parc.entity.*;
import com.gestion.parc.repository.*;
import com.gestion.parc.service.AffectationService;
import com.gestion.parc.service.MouvementService;
import com.gestion.parc.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AffectationServiceImpl implements AffectationService {

    @Autowired
    private AffectationRepository affectationRepository;

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private ServiceDepartementRepository serviceDepartementRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private MouvementService mouvementService;

    @Autowired
    private NotificationService notificationService;

    @Override
    public Affectation affecter(Long materielId, Long beneficiaireId, Long responsableId,
                                Long serviceId, Long salleId, LocalDate dateAffectation) {

        Materiel materiel = materielRepository.findById(materielId)
                .orElseThrow(() -> new RuntimeException("Materiel non trouve"));

        if (materiel.getStatut() != StatutMateriel.DISPONIBLE) {
            throw new RuntimeException("Ce materiel n'est pas disponible. Statut actuel : " + materiel.getStatut());
        }

        Utilisateur beneficiaire = utilisateurRepository.findById(beneficiaireId)
                .orElseThrow(() -> new RuntimeException("Beneficiaire non trouve"));

        Utilisateur responsable = utilisateurRepository.findById(responsableId)
                .orElseThrow(() -> new RuntimeException("Responsable non trouve"));

        Affectation affectation = new Affectation();
        affectation.setMateriel(materiel);
        affectation.setBeneficiaire(beneficiaire);
        affectation.setResponsable(responsable);
        affectation.setDateAffectation(dateAffectation != null ? dateAffectation : LocalDate.now());
        affectation.setStatut(StatutAffectation.EN_COURS);

        if (serviceId != null) {
            ServiceDepartement service = serviceDepartementRepository.findById(serviceId)
                    .orElseThrow(() -> new RuntimeException("Service non trouve"));
            affectation.setServiceDepartement(service);
        }

        if (salleId != null) {
            Salle salle = salleRepository.findById(salleId)
                    .orElseThrow(() -> new RuntimeException("Salle non trouvee"));
            affectation.setSalle(salle);
        }

        materiel.setStatut(StatutMateriel.AFFECTE);
        materielRepository.save(materiel);

        Affectation saved = affectationRepository.save(affectation);

        String descriptionMouvement = "Affecte a : " + beneficiaire.getNom() + " " + beneficiaire.getPrenom();
        mouvementService.enregistrer(materiel.getId(), responsableId, TypeAction.AFFECTATION, descriptionMouvement);

        // Notifie le beneficiaire qu'il a recu un nouveau materiel
        String messageNotif = "Vous avez recu un nouveau materiel : " + materiel.getMarque() + " " + materiel.getModele();
        notificationService.creer(beneficiaireId, materiel.getId(), TypeNotification.NOUVELLE_AFFECTATION, messageNotif);

        return saved;
    }

    @Override
    public Affectation restituer(Long affectationId, EtatMateriel etatRetour, String observations) {
        Affectation affectation = affectationRepository.findById(affectationId)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvee"));

        if (affectation.getStatut() == StatutAffectation.CLOTUREE) {
            throw new RuntimeException("Cette affectation est deja cloturee");
        }

        affectation.setDateRestitution(LocalDate.now());
        affectation.setEtatRetour(etatRetour);
        affectation.setObservations(observations);
        affectation.setStatut(StatutAffectation.CLOTUREE);

        Materiel materiel = affectation.getMateriel();
        materiel.setEtat(etatRetour);

        if (etatRetour == EtatMateriel.DEFECTUEUX) {
            materiel.setStatut(StatutMateriel.EN_MAINTENANCE);
        } else {
            materiel.setStatut(StatutMateriel.DISPONIBLE);
        }
        materielRepository.save(materiel);

        Affectation saved = affectationRepository.save(affectation);

        String descriptionMouvement = "Restitution par : " + affectation.getBeneficiaire().getNom() + " - Etat : " + etatRetour;
        mouvementService.enregistrer(materiel.getId(), affectation.getResponsable().getId(), TypeAction.RESTITUTION, descriptionMouvement);

        return saved;
    }

    @Override
    public Affectation getById(Long id) {
        return affectationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvee"));
    }

    @Override
    public List<Affectation> getAll() {
        return affectationRepository.findAll();
    }

    @Override
    public List<Affectation> getByMateriel(Long materielId) {
        return affectationRepository.findByMaterielId(materielId);
    }

    @Override
    public List<Affectation> getByBeneficiaire(Long beneficiaireId) {
        return affectationRepository.findByBeneficiaireId(beneficiaireId);
    }

    @Override
    public List<Affectation> getEnCours() {
        return affectationRepository.findByStatut(StatutAffectation.EN_COURS);
    }
}