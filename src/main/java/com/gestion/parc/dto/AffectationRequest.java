package com.gestion.parc.dto;

import lombok.Data;

@Data
public class AffectationRequest {
    private Long materielId;
    private Long beneficiaireId;
    private Long serviceId;
    private Long salleId;
    private Long responsableId;
    private String observations;
}