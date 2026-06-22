package com.gestion.parc.dto;

import com.gestion.parc.entity.EtatMateriel;
import lombok.Data;

@Data
public class RestitutionRequest {
    private EtatMateriel etatRetour;
    private String observations;
}