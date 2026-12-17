package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "employes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEmploye;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(length = 20)
    private String telephone;

    @Column(name = "date_embauche", nullable = false)
    private LocalDate dateEmbauche;

    // Relation : Un employé travaille dans UN site
    @ManyToOne
    @JoinColumn(name = "id_site", nullable = false)
    private Site site;

    // Relation : Un employé occupe UN poste
    @ManyToOne
    @JoinColumn(name = "id_poste", nullable = false)
    private Poste poste;
}