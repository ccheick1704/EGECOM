package com.egecom.App.Dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.math.BigDecimal;

@Data @NoArgsConstructor @AllArgsConstructor
public class MatierePremiereRequest {
    private Integer idMatiere;
    @NotBlank(message = "La désignation est obligatoire")
    private String designation;
    @NotBlank(message = "L'unité est obligatoire")
    private String unite;
    private BigDecimal stockActuel;
}