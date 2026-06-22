package com.gestion.parc.repository;

import com.gestion.parc.entity.Affectation;
import com.gestion.parc.entity.StatutAffectation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AffectationRepository extends JpaRepository<Affectation, Long> {

    List<Affectation> findByMaterielId(Long materielId);

    List<Affectation> findByBeneficiaireId(Long beneficiaireId);

    List<Affectation> findByStatut(StatutAffectation statut);

    // Pour trouver l'affectation EN_COURS d'un matériel (utile pour la restitution)
    Optional<Affectation> findByMaterielIdAndStatut(Long materielId, StatutAffectation statut);
}