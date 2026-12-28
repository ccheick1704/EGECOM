package com.egecom.App.repository;

import com.egecom.App.entity.Poteau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PoteauRepository extends JpaRepository<Poteau, Integer> {

    List<Poteau> findBySiteIdSite(Integer idSite);


    Optional<Poteau> findByProductionIdProduction(Integer idProduction);

   
    boolean existsByPoteauParentIdPoteau(Integer idPoteau);


    

    boolean existsByNumeroSerieAndDateEntreeStockAndSiteIdSite(
            String numeroSerie,
            LocalDate dateEntreeStock,
            Integer idSite);
}