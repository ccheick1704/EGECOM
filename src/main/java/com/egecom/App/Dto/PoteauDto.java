package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoteauDto {

    private Integer idPoteau;
    private String numeroSerie;
    private Integer anneeProduction;
    
    // Infos issues de la production liée
    private String codeTypePoteau;
    private String nomSite;
    
    // Calculs
    private LocalDate dateEntreeStock;
    private long ageJours;
    private String statutStock; 
    private String couleurBadge; 
    private boolean estRecycle; 
}