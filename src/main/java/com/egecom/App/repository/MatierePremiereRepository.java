package com.egecom.App.repository;
import com.egecom.App.entity.MatierePremiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatierePremiereRepository extends JpaRepository<MatierePremiere, Integer> {}