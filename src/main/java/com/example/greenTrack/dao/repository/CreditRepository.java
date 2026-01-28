package com.example.greenTrack.dao.repository;

import com.example.greenTrack.dao.entity.CreditEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public interface CreditRepository extends JpaRepository<CreditEntity, UUID> {
    List<CreditEntity> findAllByIsActiveTrue();

    @Query("SELECT c FROM CreditEntity c WHERE " +
       "c.isActive = true AND " +
       "(:name IS NULL OR LOWER(c.user.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
       "(CAST(:startDate AS date) IS NULL OR c.dateApparatus >= :startDate) AND " +
       "(CAST(:endDate AS date) IS NULL OR c.dateApparatus <= :endDate)")
    List<CreditEntity> findAllActiveWithFilters( @Param("name") String name,
        @Param("startDate") Date startDate,
        @Param("endDate") Date endDate);
}
