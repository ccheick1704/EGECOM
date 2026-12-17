package com.egecom.App.Dto;

import com.egecom.App.enums.TypeSite;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PosteDto {

    private Integer idPoste;
    private String libelle;
    private TypeSite type;
}