package com.gestion.parc.service;

import com.gestion.parc.entity.Categorie;

import java.util.List;

public interface CategorieService {

    Categorie creer(Categorie categorie);

    Categorie modifier(Long id, Categorie categorie);

    void supprimer(Long id);

    Categorie getById(Long id);

    List<Categorie> getAll();
}