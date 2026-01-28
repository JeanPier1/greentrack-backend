package com.example.greenTrack.dao.repository;

import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.utils.StatusApparatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface ApparatusRepository extends JpaRepository<ApparatusEntity, UUID> {


    List<ApparatusEntity> findAllByIsActiveTrue();

    @Query("SELECT p FROM ApparatusEntity p WHERE " +
       "p.isActive = true AND " +
       "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
       "(:type IS NULL OR LOWER(p.type) LIKE LOWER(CONCAT('%', :type, '%'))) AND " +
       "(:mark IS NULL OR LOWER(p.mark) LIKE LOWER(CONCAT('%', :mark, '%')))")
    List<ApparatusEntity> findAllByIsActiveTrueAndNameContainingIgnoreCaseAndTypeContainingIgnoreCaseAndMarkContainingIgnoreCase(@Param("name") String name,
    @Param("type") String type,
    @Param("mark") String mark);


    boolean existsByNameAndIsActiveTrue(String name);


    boolean existsByIdAndStateAndIsActiveTrue(UUID id, StatusApparatus state);

}
