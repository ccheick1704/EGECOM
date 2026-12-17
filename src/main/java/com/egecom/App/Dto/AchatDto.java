package com.egecom.App.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchatDto {
    private Integer idAchat;
    private LocalDateTime dateAchat;
    private BigDecimal montantTotal;
    private String nomFournisseur;
    private int nombreArticles;
}