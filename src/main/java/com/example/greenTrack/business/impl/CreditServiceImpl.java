package com.example.greenTrack.business.impl;

import com.example.greenTrack.business.service.CreditService;
import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.dao.entity.CreditEntity;
import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.dao.repository.ApparatusRepository;
import com.example.greenTrack.dao.repository.CreditRepository;
import com.example.greenTrack.dao.repository.UserRepository;
import com.example.greenTrack.expose.dto.CreditDto;
import com.example.greenTrack.mapper.CreditMapper;
import com.example.greenTrack.utils.StatusApparatus;
import com.example.greenTrack.utils.StatusCredit;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreditServiceImpl implements CreditService {
    private final CreditRepository creditRepository;
    private final CreditMapper creditMapper;
    private final ApparatusRepository apparatusRepository;
    private final UserRepository userRepository;

    @Override
    public List<CreditDto.Response> getAllCredits() {
        return creditMapper.entitiesToResponses(creditRepository.findAllByIsActiveTrue());
    }

    @Override
    public List<CreditDto.Response> getAllCreditsActiveAndFilters(String name, Date startDate, Date endDate) {
        return creditMapper.entitiesToResponses(creditRepository.findAllActiveWithFilters(name, startDate, endDate));
    }

    @Override
    public CreditDto.Response getCreditById(UUID id) {
        return creditMapper.entityToResponse(creditRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Credit not found with id: " + id)));
    }

    @Override
    @Transactional
    public CreditDto.Response createCredit(CreditDto.Request request) {

        ApparatusEntity apparatusEntity = apparatusRepository.findById(request.getApparatusId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));

        if (apparatusEntity.getState() != StatusApparatus.DISPONIBLE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El equipo no está disponible para préstamo");
        }

        UserEntity userEntity = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        CreditEntity creditEntity = creditMapper.requestToEntity(request);
        creditEntity.setApparatus(apparatusEntity);
        creditEntity.setUser(userEntity);
        creditEntity.setIsActive(true);
        creditEntity.setState(StatusCredit.ACTIVO);


        //  Equipo prestado
        apparatusEntity.setState(StatusApparatus.PRESTADO);
        apparatusRepository.save(apparatusEntity);

        return creditMapper.entityToResponse(creditRepository.save(creditEntity));
    }

    @Override
    @Transactional
    public CreditDto.Response updateCredit(UUID id, CreditDto.Request request) {
        CreditEntity creditEntity = creditRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Credit not found with id: " + id));

        if (creditEntity.getState() != StatusCredit.ACTIVO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El equipo no se encuentra prestado");
        }

        ApparatusEntity apparatusEntity = apparatusRepository.findById(request.getApparatusId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));

        UserEntity userEntity = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        creditEntity.setDateApparatus(request.getDateApparatus());
        creditEntity.setDateReturn(request.getDateReturn());
        creditEntity.setState(request.getState());
        creditEntity.setUser(userEntity);
        creditEntity.setApparatus(apparatusEntity);
        creditEntity.setIsActive(request.getIsActive());
        return creditMapper.entityToResponse(creditRepository.save(creditEntity));
    }

    @Override
    public CreditDto.Response updateDevolutionCredit(UUID id, CreditDto.Request request) {
        CreditEntity creditEntity = creditRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Credit not found with id: " + id));

        if (creditEntity.getState() != StatusCredit.ACTIVO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El equipo no se encuentra prestado");
        }

        ApparatusEntity apparatusEntity = apparatusRepository.findById(request.getApparatusId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));

        UserEntity userEntity = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        creditMapper.updateEntityFromRequest(request, creditEntity);
        creditEntity.setIsActive(true);
        creditEntity.setState(StatusCredit.DEVUELTO);
        creditEntity.setApparatus(apparatusEntity);
        creditEntity.setUser(userEntity);

//        Equipo disponible
        apparatusEntity.setState(StatusApparatus.DISPONIBLE);
        apparatusRepository.save(apparatusEntity);

        return creditMapper.entityToResponse(creditRepository.save(creditEntity));
    }

    @Override
    @Transactional
    public void deleteCredit(UUID id) {
        CreditEntity creditEntity = creditRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Credit not found with id: " + id));
        creditEntity.setIsActive(false);
        creditEntity.setState(StatusCredit.DEVUELTO);
        creditRepository.save(creditEntity);

        ApparatusEntity apparatusEntity = creditEntity.getApparatus();
        apparatusEntity.setState(StatusApparatus.DISPONIBLE);
        apparatusRepository.save(apparatusEntity);
    }
}
