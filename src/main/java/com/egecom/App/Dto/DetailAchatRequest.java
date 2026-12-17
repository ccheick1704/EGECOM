package com.egecom.App.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailAchatRequest {
    private Integer idMatiere;
    private BigDecimal quantite;
    private BigDecimal prixUnitaire;
}