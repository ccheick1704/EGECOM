package com.egecom.App.repository;
import com.egecom.App.entity.DetailVente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailVenteRepository extends JpaRepository<DetailVente, Integer> {
}