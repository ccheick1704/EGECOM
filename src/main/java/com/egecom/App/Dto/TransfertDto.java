package com.egecom.App.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransfertDto {
    private Integer idTransfert;
    private LocalDateTime dateTransfert;
    private String nomSiteSource;
    private String nomSiteDestination;
    private String auteur;
    private String observation;
    private int nombrePoteaux;
    private List<String> detailsPoteaux; // ex: "355/2026 - 8/200A"
}