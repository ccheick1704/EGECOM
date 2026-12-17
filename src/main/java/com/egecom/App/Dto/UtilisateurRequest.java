package com.egecom.App.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UtilisateurRequest {

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    private String nomUtilisateur;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;

    @NotNull(message = "L'ID du rôle est obligatoire")
    private Integer idRole;

    // Optionnel : Un utilisateur peut être lié à un employé (ex: le DG)
    // Mais un administrateur système pourrait ne pas être un employé.
  
    private Integer idUtilisateur;
    private Integer idSite;
    private String nomSite;
}