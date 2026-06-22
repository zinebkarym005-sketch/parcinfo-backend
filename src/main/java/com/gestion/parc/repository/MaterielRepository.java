package com.gestion.parc.repository;

import com.gestion.parc.entity.Materiel;
import com.gestion.parc.entity.StatutMateriel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterielRepository extends JpaRepository<Materiel, Long> {

    List<Materiel> findByStatut(StatutMateriel statut);
}