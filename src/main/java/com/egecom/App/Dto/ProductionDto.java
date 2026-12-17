package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductionDto {

    private Integer idProduction;
    private String numeroSerie;
    
    // Informations lisibles pour l'affichage (au lieu des IDs)
    private String codeTypePoteau; 
    private LocalDateTime dateFabrication;
    private String nomSite;
    private String nomUtilisateur;
    
    // On peut aussi ajouter le statut du poteau généré pour le DG
    private String statutPoteau;
    private Integer IdType;
    private Integer IdSite;
}