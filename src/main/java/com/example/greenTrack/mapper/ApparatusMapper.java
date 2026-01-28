package com.example.greenTrack.mapper;

import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.expose.dto.ApparatusDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
@Component
public interface ApparatusMapper {
   List<ApparatusDto.Response> entitiesToResponses(List<ApparatusEntity> entities);
   ApparatusDto.Response entityToResponse(ApparatusEntity entity);
   ApparatusEntity requestToEntity(ApparatusDto.Request request);
   void updateEntityFromRequest( ApparatusDto.Request request, @MappingTarget ApparatusEntity apparatusEntity);
}
