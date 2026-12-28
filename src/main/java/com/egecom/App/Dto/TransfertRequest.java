package com.egecom.App.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransfertRequest {

    @NotNull(message = "Le site source est obligatoire")
    private Integer idSiteSource;

    @NotNull(message = "L'entrepôt de destination est obligatoire")
    private Integer idSiteDestination;

    private String observation;

    private List<Integer> idPoteaux;
}