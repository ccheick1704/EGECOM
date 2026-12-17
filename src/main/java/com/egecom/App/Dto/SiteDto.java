package com.egecom.App.Dto;

import com.egecom.App.enums.TypeSite;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SiteDto {

    private Integer idSite;
    private String nom;
    private TypeSite type;
}