package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "utilisateurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUtilisateur;

    @Column(name = "nom_utilisateur", nullable = false, unique = true, length = 100)
    private String nomUtilisateur;

    @Column(name = "mot_de_passe", nullable = false)
    private String motDePasse;

    // Un utilisateur possède UN rôle (DG, Chef Usine, Comptable...)
    @ManyToOne
    @JoinColumn(name = "id_role", nullable = false)
    private Role role;

    // ⚠️ NOUVEAU : Lien avec l'Usine
    // On le met en "nullable = true" car le DG ou le DAF n'est pas rattaché à une seule usine.
    @ManyToOne
    @JoinColumn(name = "id_site")
    private Site site;
}