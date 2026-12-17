package com.egecom.App.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenteRequest {

    // --- Gestion du Client ---
    private boolean estNouveauClient;
    private Integer idClient;
    private String nomNouveauClient;
    private String prenomNouveauClient;
    private String telephoneNouveauClient;
    private String adresseNouveauClient;
  
    
    // --- Gestion des Poteaux ---
    @NotEmpty(message = "Vous devez sélectionner au moins un poteau")
    private List<Integer> idPoteaux;

    @NotNull(message = "Le prix unitaire est obligatoire")
    private BigDecimal prixUnitaire;
}