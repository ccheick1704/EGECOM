package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "types_poteaux")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypePoteau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idType;

    // La longueur en mètres (ex: 9, 10, 12...)
    @Column(nullable = false)
    private Integer longueur; 

    // La charge en daN (ex: 200, 1000, 1250...)
    @Column(nullable = false)
    private Integer charge; 

    // La série (A ou B)
    @Column(nullable = false, length = 5)
    private String serie; 

    // Le code complet généré (ex: "9/1250B")
    // La contrainte unique empêche d'avoir deux fois le même type
    @Column(name = "code_type", nullable = false, unique = true, length = 50)
    private String codeType; 
}