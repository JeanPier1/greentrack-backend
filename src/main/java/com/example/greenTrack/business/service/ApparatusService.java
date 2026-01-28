package com.example.greenTrack.business.service;

import com.example.greenTrack.expose.dto.ApparatusDto;

import java.util.List;
import java.util.UUID;

public interface ApparatusService {
   List<ApparatusDto.Response> getAllApparatus();
   List<ApparatusDto.Response> getAllApparatusActiveAndFilters(String name, String type, String mark);
   ApparatusDto.Response getApparatusById(UUID id);
   ApparatusDto.Response createApparatus(ApparatusDto.Request apparatus);
   ApparatusDto.Response updateApparatus(UUID id, ApparatusDto.Request apparatus);
   void deleteApparatus(UUID id);

}
