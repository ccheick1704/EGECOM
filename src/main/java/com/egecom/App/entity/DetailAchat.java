package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "details_achats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailAchat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetailAchat;

    @Column(nullable = false)
    private BigDecimal quantite;

    @Column(name = "prix_unitaire", nullable = false)
    private BigDecimal prixUnitaire;

    @ManyToOne
    @JoinColumn(name = "id_achat", nullable = false)
    private Achat achat;

    @ManyToOne
    @JoinColumn(name = "id_matiere", nullable = false)
    private MatierePremiere matierePremiere;
}