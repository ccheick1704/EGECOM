package com.egecom.App.repository;
import com.egecom.App.entity.Vente;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Integer> {
	  List<Vente> findBySiteIdSiteOrderByDateVenteDesc(Integer idSite);
}