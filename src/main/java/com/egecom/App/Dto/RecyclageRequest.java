package com.egecom.App.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecyclageRequest {

    @NotNull(message = "L'ID du poteau endommagé est obligatoire")
    private Integer idPoteauEndommage;

    // Informations pour le NOUVEAU poteau fabriqué avec le fer récupéré
    @NotNull(message = "Le nouveau numéro de série est obligatoire")
    private String nouveauNumeroSerie;

    @NotNull(message = "Le nouveau type de poteau est obligatoire")
    private Integer idNouveauType;
}