package com.egecom.App.Dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class FournisseurRequest {
    private Integer idFournisseur;
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    private String prenom;
    private String contact;
}