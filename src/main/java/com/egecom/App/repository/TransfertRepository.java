package com.egecom.App.repository;

import com.egecom.App.entity.Transfert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransfertRepository extends JpaRepository<Transfert, Integer> {

    // Transferts impliquant une usine (comme source ou destination)
    List<Transfert> findBySiteSourceIdSiteOrSiteDestinationIdSiteOrderByDateTransfertDesc(
            Integer idSource, Integer idDestination);
}