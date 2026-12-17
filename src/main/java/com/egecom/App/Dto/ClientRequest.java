package com.egecom.App.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequest {
    private Integer idClient;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String prenom;
    private String telephone;
    private String adresse;
}