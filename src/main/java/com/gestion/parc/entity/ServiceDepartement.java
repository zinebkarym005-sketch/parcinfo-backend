package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Nommé "ServiceDepartement" (et non "Service") pour éviter tout conflit
// avec l'annotation @Service de Spring qu'on utilisera dans d'autres fichiers.
@Entity
@Table(name = "services")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceDepartement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String description;
}