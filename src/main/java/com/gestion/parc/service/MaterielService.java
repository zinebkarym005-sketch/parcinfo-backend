package com.gestion.parc.service;

import com.gestion.parc.entity.EtatMateriel;
import com.gestion.parc.entity.Materiel;
import com.gestion.parc.entity.StatutMateriel;

import java.util.List;

public interface MaterielService {

    // Scénario 1 : Ajouter un équipement
    Materiel creer(Materiel materiel);

    Materiel modifier(Long id, Materiel materiel);

    void supprimer(Long id);

    Materiel getById(Long id);

    List<Materiel> getAll();

    List<Materiel> getByStatut(StatutMateriel statut);

    // Recherche multicritère (point 6.9)
    List<Materiel> recherche(String codeInventaire, String marque, String modele,
                             Long categorieId, EtatMateriel etat, StatutMateriel statut);
}