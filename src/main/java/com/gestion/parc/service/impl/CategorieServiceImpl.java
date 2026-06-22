package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Categorie;
import com.gestion.parc.repository.CategorieRepository;
import com.gestion.parc.service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieServiceImpl implements CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    @Override
    public Categorie creer(Categorie categorie) {
        if (categorie.getParent() != null && categorie.getParent().getId() != null) {
            Categorie parent = categorieRepository.findById(categorie.getParent().getId())
                    .orElseThrow(() -> new RuntimeException("Catégorie parente non trouvée"));
            categorie.setParent(parent);
        }
        return categorieRepository.save(categorie);
    }

    @Override
    public Categorie modifier(Long id, Categorie categorieModifiee) {
        Categorie existante = getById(id);
        existante.setNom(categorieModifiee.getNom());
        existante.setDescription(categorieModifiee.getDescription());
        return categorieRepository.save(existante);
    }

    @Override
    public void supprimer(Long id) {
        categorieRepository.delete(getById(id));
    }

    @Override
    public Categorie getById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée : " + id));
    }

    @Override
    public List<Categorie> getAll() {
        return categorieRepository.findAll();
    }
}