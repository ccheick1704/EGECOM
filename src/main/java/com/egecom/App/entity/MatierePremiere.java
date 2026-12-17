package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "matieres_premieres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatierePremiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMatiere;

    @Column(nullable = false, length = 100)
    private String designation; // Ex: Ciment, Fer

    @Column(nullable = false, length = 20)
    private String unite; // Ex: Sacs, Barres

    @Column(name = "stock_actuel")
    private BigDecimal stockActuel = BigDecimal.ZERO;
}