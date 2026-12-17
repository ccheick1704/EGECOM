package com.egecom.App.repository;

import com.egecom.App.entity.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductionRepository extends JpaRepository<Production, Integer> {
    
    
    List<Production> findBySiteIdSiteOrderByDateFabricationDesc(Integer idSite);
}