package com.egecom.App.Dto;

import com.egecom.App.enums.TypeSite;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PosteRequest {
	private Integer idPoste;

    @NotBlank(message = "Le libellé du poste est obligatoire")
    private String libelle;

    @NotNull(message = "Le type de site (USINE1, USINE2, BUREAU) est obligatoire")
    private TypeSite type;
}