package com.egecom.App.repository;

import com.egecom.App.entity.Poteau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PoteauRepository extends JpaRepository<Poteau, Integer> {
    
  
    boolean existsByNumeroSerieAndAnneeProductionAndSiteIdSite(String numeroSerie, Integer anneeProduction, Integer idSite);
    
    boolean existsByPoteauParentIdPoteau(Integer idPoteau);

    
    
    Optional<Poteau> findByProductionIdProduction(Integer idProduction);
    
    
    List<Poteau> findBySiteIdSite(Integer idSite);
    
 // Recherche des poteaux par type (toutes usines)
    List<Poteau> findByProductionTypePoteauCodeTypeContainingIgnoreCase(String codeType);

    // Recherche des poteaux par type, limitée à une usine
    List<Poteau> findByProductionTypePoteauCodeTypeContainingIgnoreCaseAndSiteIdSite(String codeType, Integer idSite);
}