package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoteauDto {

    // --- Identité du poteau ---
    private Integer idPoteau;
    private String numeroSerie;
    private Integer anneeProduction;
    private LocalDate dateEntreeStock;

    // --- Informations de production ---
    private String codeTypePoteau;
    private Integer idType;     

    // --- Informations de site ---
    private String nomSite;
    private Integer idSite;     

    // --- Calculs & statut ---
    private long ageJours;
    private String statutStock;     
    private String couleurBadge;    
    private boolean estRecycle;     
}