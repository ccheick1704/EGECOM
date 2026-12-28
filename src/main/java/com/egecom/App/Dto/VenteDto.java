package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenteDto {
    private Integer idVente;
    private LocalDateTime dateVente;
   
    private String nomClient;
    private int nombrePoteaux;
    private BigDecimal montantTotal;
    private List<String> detailsPoteaux;
    private List<LigneVenteDetailDto> lignesDetail;
}