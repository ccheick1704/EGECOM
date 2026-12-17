package com.egecom.App.Dto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchatRequest {
    @NotNull(message = "Le fournisseur est obligatoire")
    
    
    private List<DetailAchatRequest> details;
    
    
    private boolean estNouveauFournisseur;
    private Integer idFournisseur;
    private String nomNouveauFournisseur;
    private String prenomNouveauFournisseur;
    private String contactNouveauFournisseur;

    
}