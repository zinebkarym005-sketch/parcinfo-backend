package com.gestion.parc.repository;

import com.gestion.parc.entity.DemandeMateriel;
import com.gestion.parc.entity.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DemandeMaterielRepository extends JpaRepository<DemandeMateriel, Long> {

    List<DemandeMateriel> findByDemandeurIdOrderByDateDemandeDesc(Long demandeurId);

    List<DemandeMateriel> findByStatutOrderByDateDemandeDesc(StatutDemande statut);

    List<DemandeMateriel> findAllByOrderByDateDemandeDesc();
}