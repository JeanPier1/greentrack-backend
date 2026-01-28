package com.example.greenTrack.expose.controller;

import com.example.greenTrack.business.service.CreditService;
import com.example.greenTrack.expose.dto.CreditDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/prestamos")
@AllArgsConstructor
public class CreditController {


    private final CreditService creditService;


    @GetMapping
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con los préstamos")
    public ResponseEntity<List<CreditDto.Response>> getAllCredits() {
        return ResponseEntity.ok(creditService.getAllCredits());
    }

    @GetMapping("/filtrar")
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con los préstamos filtrados")
    public ResponseEntity<List<CreditDto.Response>> getAllCreditsActiveAndFilters(@RequestParam(required = false) String name,
                                                                                  @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)  Date startDate,
                                                                                  @RequestParam(required = false)  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date endDate) {
        return ResponseEntity.ok(creditService.getAllCreditsActiveAndFilters(name, startDate, endDate));
    }

    @GetMapping("/{id}")
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con un préstamo específico by ID")
    public ResponseEntity<CreditDto.Response> getCreditById(@PathVariable UUID id) {
        return ResponseEntity.ok(creditService.getCreditById(id));
    }

    @PostMapping
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con la creación de un préstamo")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<CreditDto.Response> createCredit(@Valid @RequestBody CreditDto.Request credit) {
        return ResponseEntity.ok(creditService.createCredit(credit));
    }

    @PutMapping("/{id}/devolucion")
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con la actualización de la devolución de un préstamo")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<CreditDto.Response> updateDevolutionCredit(@PathVariable UUID id, @Valid @RequestBody CreditDto.Request credit) {
        return ResponseEntity.ok(creditService.updateDevolutionCredit(id, credit));
    }

    @PutMapping("/{id}")
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con la actualización de un préstamo")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CreditDto.Response> updateCredit(@PathVariable UUID id, @Valid @RequestBody CreditDto.Request credit) {
        return ResponseEntity.ok(creditService.updateCredit(id, credit));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Tag(name = "Prestamos", description = "Operaciones relacionadas con la eliminación de un préstamo")
    public ResponseEntity<Void> deleteCredit(@PathVariable UUID id) {
        creditService.deleteCredit(id);
        return ResponseEntity.noContent().build();
    }
}

