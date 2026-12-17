package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "productions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Production {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduction;

    @Column(name = "numero_serie", nullable = false)
    private String numeroSerie;

    @Column(name = "date_fabrication", nullable = false)
    private LocalDateTime dateFabrication;

    @ManyToOne
    @JoinColumn(name = "id_type", nullable = false)
    private TypePoteau typePoteau;

    @ManyToOne
    @JoinColumn(name = "id_site", nullable = false)
    private Site site;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur", nullable = true) 
    private Utilisateur utilisateur;
}