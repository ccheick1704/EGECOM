package com.egecom.App.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypePoteauRequest {

    private Integer idType; // <-- Ajouté

    @NotNull(message = "La longueur est obligatoire")
    private Integer longueur;

    @NotNull(message = "La charge est obligatoire")
    private Integer charge;

    @NotBlank(message = "La série est obligatoire")
    private String serie;
}