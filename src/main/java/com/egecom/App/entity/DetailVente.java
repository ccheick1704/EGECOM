package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal; // <-- Nouvel import

@Entity
@Table(name = "details_ventes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailVente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetailVente;

    // ⚠️ Utilisation de BigDecimal pour l'argent
    @Column(name = "prix_unitaire", nullable = false)
    private BigDecimal prixUnitaire;

    @ManyToOne
    @JoinColumn(name = "id_vente", nullable = false)
    private Vente vente;

    @OneToOne
    @JoinColumn(name = "id_poteau", nullable = false, unique = true)
    private Poteau poteau;
}