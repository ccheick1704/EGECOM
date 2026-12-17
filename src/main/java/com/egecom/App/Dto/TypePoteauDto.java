package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypePoteauDto {

    private Integer idType;
    private Integer longueur;
    private Integer charge;
    private String serie;
    
    // C'est le code généré automatiquement (ex: "9/1250B")
    private String codeType; 
}