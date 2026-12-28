package com.egecom.App.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenteRequest {

    // --- Client ---
    private boolean estNouveauClient;
    private Integer idClient;
    private String nomNouveauClient;
    private String prenomNouveauClient;
    private String telephoneNouveauClient;
    private String adresseNouveauClient;

    // --- Site ---
    @NotNull(message = "Le site est obligatoire")
    private Integer idSite;

    // --- Lignes de vente ---
    @NotEmpty(message = "Vous devez ajouter au moins une ligne de vente")
    private List<LigneVenteRequest> lignes;
}