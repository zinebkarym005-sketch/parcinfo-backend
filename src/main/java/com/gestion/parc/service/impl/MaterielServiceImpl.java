package com.gestion.parc.service.impl;

import com.gestion.parc.entity.*;
import com.gestion.parc.repository.CategorieRepository;
import com.gestion.parc.repository.FournisseurRepository;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.repository.SalleRepository;
import com.gestion.parc.service.MaterielService;
import com.gestion.parc.service.MouvementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterielServiceImpl implements MaterielService {

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private MouvementService mouvementService;

    @Override
    public Materiel creer(Materiel materiel) {
        boolean codeExiste = materielRepository.findAll().stream()
                .anyMatch(m -> m.getCodeInventaire().equals(materiel.getCodeInventaire()));

        if (codeExiste) {
            throw new RuntimeException("Ce code inventaire existe deja");
        }

        if (materiel.getCategorie() != null && materiel.getCategorie().getId() != null) {
            Categorie categorie = categorieRepository.findById(materiel.getCategorie().getId())
                    .orElseThrow(() -> new RuntimeException("Categorie non trouvee"));
            materiel.setCategorie(categorie);
        }

        if (materiel.getStatut() == null) {
            materiel.setStatut(StatutMateriel.DISPONIBLE);
        }
        if (materiel.getEtat() == null) {
            materiel.setEtat(EtatMateriel.NEUF);
        }

        Materiel saved = materielRepository.save(materiel);

        String description = "Ajout du materiel : " + saved.getMarque() + " " + saved.getModele();
        mouvementService.enregistrer(saved.getId(), null, TypeAction.CREATION, description);

        return saved;
    }

    @Override
    public Materiel modifier(Long id, Materiel materielModifie) {
        Materiel existant = getById(id);

        existant.setMarque(materielModifie.getMarque());
        existant.setModele(materielModifie.getModele());
        existant.setNumeroSerie(materielModifie.getNumeroSerie());
        existant.setDateAchat(materielModifie.getDateAchat());
        existant.setDateFinGarantie(materielModifie.getDateFinGarantie());
        existant.setCommentaire(materielModifie.getCommentaire());

        if (materielModifie.getEtat() != null) {
            existant.setEtat(materielModifie.getEtat());
        }
        if (materielModifie.getStatut() != null) {
            existant.setStatut(materielModifie.getStatut());
        }
        if (materielModifie.getCategorie() != null) {
            Categorie categorie = categorieRepository.findById(materielModifie.getCategorie().getId())
                    .orElseThrow(() -> new RuntimeException("Categorie non trouvee"));
            existant.setCategorie(categorie);
        }

        Materiel saved = materielRepository.save(existant);

        String description = "Modification du materiel : " + saved.getMarque() + " " + saved.getModele();
        mouvementService.enregistrer(saved.getId(), null, TypeAction.MODIFICATION, description);

        return saved;
    }

    @Override
    public void supprimer(Long id) {
        Materiel materiel = getById(id);

        String description = "Suppression du materiel : " + materiel.getMarque() + " " + materiel.getModele();
        mouvementService.enregistrer(materiel.getId(), null, TypeAction.SUPPRESSION, description);

        materielRepository.delete(materiel);
    }

    @Override
    public Materiel getById(Long id) {
        return materielRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materiel non trouve"));
    }

    @Override
    public List<Materiel> getAll() {
        return materielRepository.findAll();
    }

    @Override
    public List<Materiel> getByStatut(StatutMateriel statut) {
        return materielRepository.findByStatut(statut);
    }

    @Override
    public List<Materiel> recherche(String codeInventaire, String marque, String modele,
                                    Long categorieId, EtatMateriel etat, StatutMateriel statut) {

        return materielRepository.findAll().stream()
                .filter(m -> codeInventaire == null || m.getCodeInventaire().toLowerCase().contains(codeInventaire.toLowerCase()))
                .filter(m -> marque == null || m.getMarque().toLowerCase().contains(marque.toLowerCase()))
                .filter(m -> modele == null || m.getModele().toLowerCase().contains(modele.toLowerCase()))
                .filter(m -> categorieId == null || (m.getCategorie() != null && m.getCategorie().getId().equals(categorieId)))
                .filter(m -> etat == null || m.getEtat() == etat)
                .filter(m -> statut == null || m.getStatut() == statut)
                .collect(Collectors.toList());
    }
}