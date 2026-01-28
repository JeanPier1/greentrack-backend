package com.example.greenTrack.expose.controller;

import com.example.greenTrack.business.service.ApparatusService;
import com.example.greenTrack.expose.dto.ApparatusDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/equipos")
@AllArgsConstructor
public class ApparatusController {

    private final ApparatusService apparatusService;


    @GetMapping
    @Tag(name = "Equipos", description = "Operaciones relacionadas con los equipos")
    public ResponseEntity<List<ApparatusDto.Response>> getAllApparatus() {
        return ResponseEntity.ok(apparatusService.getAllApparatus());
    }

    @GetMapping("/filtrar")
    @Tag(name = "Equipos", description = "Operaciones relacionadas con los equipos filtrados")
    public ResponseEntity<List<ApparatusDto.Response>> getAllApparatusActiveAndFilters(@RequestParam(required = false) String name, @RequestParam(required = false) String type, @RequestParam(required = false) String mark) {
        return ResponseEntity.ok(apparatusService.getAllApparatusActiveAndFilters(name, type, mark));
    }


    @GetMapping("/{id}")
    @Tag(name = "Equipos", description = "Operaciones relacionadas con un equipo específico by ID")
    public ResponseEntity<ApparatusDto.Response> getApparatusById(@PathVariable UUID id) {
        return ResponseEntity.ok(apparatusService.getApparatusById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Tag(name = "Equipos", description = "Operaciones relacionadas con la creación de un equipo")
    public ResponseEntity<ApparatusDto.Response> createApparatus(@Valid @RequestBody ApparatusDto.Request apparatus) {
        return ResponseEntity.ok(apparatusService.createApparatus(apparatus));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Tag(name = "Equipos", description = "Operaciones relacionadas con la actualización de un equipo")
    public ResponseEntity<ApparatusDto.Response> updateApparatus(@PathVariable UUID id, @Valid @RequestBody ApparatusDto.Request apparatus) {
        return ResponseEntity.ok(apparatusService.updateApparatus(id, apparatus));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Tag(name = "Equipos", description = "Operaciones relacionadas con la eliminación de un equipo")
    public ResponseEntity<Void> deleteApparatus(@PathVariable UUID id) {
        apparatusService.deleteApparatus(id);
        return ResponseEntity.noContent().build();
    }


}
