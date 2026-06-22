package com.gestion.parc.service;

import com.gestion.parc.entity.Fournisseur;

import java.util.List;

public interface FournisseurService {

    Fournisseur creer(Fournisseur fournisseur);

    Fournisseur modifier(Long id, Fournisseur fournisseur);

    void supprimer(Long id);

    Fournisseur getById(Long id);

    List<Fournisseur> getAll();
}