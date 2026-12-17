package com.egecom.App.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductionRequest {
	private Integer idProduction;

    @NotNull(message = "Le numéro de série est obligatoire")
   
    private String numeroSerie;

    @NotNull(message = "Le type de poteau est obligatoire")
    private Integer idType;

    @NotNull(message = "L'ID du site est obligatoire")
    private Integer idSite;

    // AJOUT : La date de production choisie par l'opérateur
    @NotNull(message = "La date de production est obligatoire")
    private LocalDate dateProduction;
}