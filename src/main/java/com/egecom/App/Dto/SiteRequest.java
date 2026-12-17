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
public class SiteRequest {
	private Integer idSite;

    @NotBlank(message = "Le nom du site est obligatoire")
    private String nom;

    @NotNull(message = "Le type de site (USINE1, USINE2, BUREAU) est obligatoire")
    private TypeSite type;
}