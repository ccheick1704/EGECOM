package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UtilisateurDto {

    private Integer idUtilisateur;
    private String nomUtilisateur;
    
    // On renvoie les libellés au lieu des IDs pour faciliter l'affichage
    private String nomRole; 
    private Integer idRole; 
    private Integer idSite;
    private String nomSite;
   
    
    
    // ⚠️ JAMAIS de motDePasse ici ! On ne renvoie jamais le mot de passe au Frontend.
}