package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDto {

    private Integer idEmploye;
    private String nom;
    private String prenom;
    private String telephone;
    private LocalDate dateEmbauche;
    
    // Informations lisibles pour l'utilisateur
    private String nomSite;     // Ex: "Usine 1"
    private String libellePoste; // Ex: "Opérateur"
    private Integer idSite;
    private Integer idPoste;
}