package com.egecom.App.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneVenteRequest {

    @NotNull(message = "Le type de poteau est obligatoire")
    private Integer idType;

 // Les poteaux précis sélectionnés (numéros de série)
    private List<Integer> idPoteaux;

    @NotNull(message = "Le prix unitaire est obligatoire")
    private BigDecimal prixUnitaire;
}