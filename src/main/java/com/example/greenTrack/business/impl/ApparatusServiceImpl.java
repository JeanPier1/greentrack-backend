package com.example.greenTrack.business.impl;

import com.example.greenTrack.business.service.ApparatusService;
import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.dao.repository.ApparatusRepository;
import com.example.greenTrack.expose.dto.ApparatusDto;
import com.example.greenTrack.mapper.ApparatusMapper;
import com.example.greenTrack.utils.StatusApparatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApparatusServiceImpl implements ApparatusService {

    private final ApparatusRepository apparatusRepository;
    private final ApparatusMapper apparatusMapper;

    @Override
    public List<ApparatusDto.Response> getAllApparatus() {
        return apparatusMapper.entitiesToResponses(apparatusRepository.findAllByIsActiveTrue());
    }

    @Override
    public List<ApparatusDto.Response> getAllApparatusActiveAndFilters(String name, String type, String mark) {
        return apparatusMapper.entitiesToResponses(apparatusRepository.findAllByIsActiveTrueAndNameContainingIgnoreCaseAndTypeContainingIgnoreCaseAndMarkContainingIgnoreCase(name, type, mark));
    }

    @Override
    public ApparatusDto.Response getApparatusById(UUID id) {
        return apparatusMapper.entityToResponse(apparatusRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Apparatus not found with id: " + id)));
    }

    @Override
    @Transactional
    public ApparatusDto.Response createApparatus(ApparatusDto.Request apparatus) {
        boolean exists = apparatusRepository.existsByNameAndIsActiveTrue(apparatus.getName());
        if (exists) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El equipo ya existe con ese nombre");
        }
        ApparatusEntity apparatusEntity = apparatusMapper.requestToEntity(apparatus);
        apparatusEntity.setState(StatusApparatus.DISPONIBLE);
        apparatusEntity.setIsActive(true);
        return  apparatusMapper.entityToResponse(apparatusRepository.save(apparatusEntity));
    }

    @Override
    @Transactional
    public ApparatusDto.Response updateApparatus(UUID id, ApparatusDto.Request apparatus) {
        ApparatusEntity apparatusEntity = apparatusRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Apparatus not found with id: " + id));
         boolean exists = apparatusRepository.existsByNameAndIsActiveTrue(apparatus.getName());
        if (exists) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El equipo ya existe con ese nombre");
        }
        apparatusMapper.updateEntityFromRequest(apparatus, apparatusEntity);
        apparatusEntity.setIsActive(true);
        return  apparatusMapper.entityToResponse(apparatusRepository.save(apparatusEntity));
    }

    @Override
    @Transactional
    public void deleteApparatus(UUID id) {
        ApparatusEntity apparatusEntity = apparatusRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Apparatus not found with id: " + id));
        apparatusEntity.setIsActive(false);
        apparatusRepository.save(apparatusEntity);
    }
}
