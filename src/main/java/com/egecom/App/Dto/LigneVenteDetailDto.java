package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneVenteDetailDto {
    private String codeType;
    private Integer quantite;
    private BigDecimal prixUnitaire;
    private BigDecimal montant;
    private List<String> numerosSerie;
}