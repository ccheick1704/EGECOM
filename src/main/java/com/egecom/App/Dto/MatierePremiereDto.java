package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatierePremiereDto {
    private Integer idMatiere;
    private String designation;
    private String unite;
    private BigDecimal stockActuel;
}