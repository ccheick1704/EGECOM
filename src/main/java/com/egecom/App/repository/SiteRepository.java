package com.egecom.App.repository;

import com.egecom.App.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SiteRepository extends JpaRepository<Site, Integer> {
    // C'est tout ! 
    // Spring génère automatiquement : save(), findAll(), findById(), deleteById(), etc.
}