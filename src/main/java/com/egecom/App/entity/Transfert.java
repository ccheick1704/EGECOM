package com.egecom.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "transferts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transfert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTransfert;

    @Column(name = "date_transfert", nullable = false)
    private LocalDateTime dateTransfert;

    @ManyToOne
    @JoinColumn(name = "id_site_source", nullable = false)
    private Site siteSource;

    @ManyToOne
    @JoinColumn(name = "id_site_destination", nullable = false)
    private Site siteDestination;

    @Column(length = 100)
    private String auteur;

    @Column(length = 255)
    private String observation;

    @ManyToMany
    @JoinTable(name = "transfert_poteaux",
               joinColumns = @JoinColumn(name = "id_transfert"),
               inverseJoinColumns = @JoinColumn(name = "id_poteau"))
    private List<Poteau> poteaux;
}