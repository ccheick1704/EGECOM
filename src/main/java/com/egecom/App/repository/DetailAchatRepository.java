package com.egecom.App.repository;
import com.egecom.App.entity.DetailAchat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailAchatRepository extends JpaRepository<DetailAchat, Integer> {}