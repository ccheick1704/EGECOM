package com.egecom.App.entity;

import com.egecom.App.enums.StatutPoteau;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Table(name = "poteaux",
       uniqueConstraints = @UniqueConstraint(
               name = "uniq_poteau_par_date",
               columnNames = {"numero_serie", "date_entree_stock", "id_site"}))

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Poteau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPoteau;

    @OneToOne
    @JoinColumn(name = "id_production", nullable = false, unique = true)
    private Production production;

    @Column(name = "numero_serie", nullable = false)
    private String numeroSerie;

    @Column(name = "annee_production", nullable = false)
    private Integer anneeProduction;

    @Column(name = "date_entree_stock", nullable = false)
    private LocalDate dateEntreeStock;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_stock", nullable = false)
    private StatutPoteau statutStock;

    @ManyToOne
    @JoinColumn(name = "id_site", nullable = false)
    private Site site;

    @ManyToOne
    @JoinColumn(name = "id_poteau_parent")
    private Poteau poteauParent;
}