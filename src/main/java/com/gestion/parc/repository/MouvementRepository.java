package com.gestion.parc.repository;

import com.gestion.parc.entity.Mouvement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MouvementRepository extends JpaRepository<Mouvement, Long> {

    List<Mouvement> findByMaterielIdOrderByDateActionDesc(Long materielId);

    List<Mouvement> findAllByOrderByDateActionDesc();
}