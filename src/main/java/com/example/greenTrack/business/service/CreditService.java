package com.example.greenTrack.business.service;

import com.example.greenTrack.expose.dto.CreditDto;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface CreditService {
   List<CreditDto.Response> getAllCredits();
   List<CreditDto.Response> getAllCreditsActiveAndFilters(String name, Date startDate, Date endDate);

   CreditDto.Response getCreditById(UUID id);
   CreditDto.Response createCredit(CreditDto.Request request);
   CreditDto.Response updateCredit(UUID id, CreditDto.Request request);
   CreditDto.Response updateDevolutionCredit(UUID id, CreditDto.Request request);
   void deleteCredit(UUID id);
}
