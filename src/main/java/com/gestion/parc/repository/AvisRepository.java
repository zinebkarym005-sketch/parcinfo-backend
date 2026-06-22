package com.gestion.parc.repository;

import com.gestion.parc.entity.Avis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AvisRepository extends JpaRepository<Avis, Long> {

    List<Avis> findByMaterielId(Long materielId);

    Optional<Avis> findByAffectationId(Long affectationId);

    List<Avis> findByBeneficiaireId(Long beneficiaireId);
}