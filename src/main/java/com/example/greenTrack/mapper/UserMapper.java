package com.example.greenTrack.mapper;

import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.expose.dto.UserDto;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
@Component
public interface UserMapper {
    List<UserDto.Response> entitiesToResponses(List<UserEntity> entities);
    UserDto.Response entityToResponse(UserEntity entity);
    UserEntity requestToEntity(UserDto.Request request);
}
