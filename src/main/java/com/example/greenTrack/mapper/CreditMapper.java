package com.example.greenTrack.mapper;


import com.example.greenTrack.dao.entity.CreditEntity;
import com.example.greenTrack.expose.dto.CreditDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
@Component
public interface CreditMapper {

    List<CreditDto.Response> entitiesToResponses(List<CreditEntity> entities);

    CreditDto.Response entityToResponse(CreditEntity entity);

    @Mapping(target = "apparatus.id", source = "apparatusId")
    @Mapping(target = "user.id", source = "userId")
    CreditEntity requestToEntity(CreditDto.Request request);

    @Mapping(target = "apparatus.id", source = "apparatusId")
    @Mapping(target = "user.id", source = "userId")
    void updateEntityFromRequest(CreditDto.Request request, @MappingTarget CreditEntity creditEntity);
}
