package com.example.greenTrack.expose.controller;

import com.example.greenTrack.business.service.UserService;
import com.example.greenTrack.expose.dto.UserDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
  private final UserService userService;


  @GetMapping
  @Tag(name="Usuarios", description = "Operaciones relacionadas con lo usuarios")
  public ResponseEntity<List<UserDto.Response>> getAllUsers(){
    return ResponseEntity.ok(userService.getAllUsers());
  }


  @GetMapping("/{id}")
  @Tag(name = "Usuarios", description = "Operaciones relacionadas con un usuarios específico by ID")
  public ResponseEntity<UserDto.Response> getUserById(@PathVariable UUID id){
      return ResponseEntity.ok(userService.getUserById(id));
  }


  @PutMapping("/{id}")
  @Tag(name = "Usuarios", description = "Operaciones realcioanadas con la acutalización de usuarios")
  public ResponseEntity<UserDto.Response> updateUser(@PathVariable UUID id, @Valid @RequestBody UserDto.RequestUpdate requestUpdate){
    return ResponseEntity.ok(userService.updateUser(id, requestUpdate));
  }


  @DeleteMapping("/{id}")
  @Tag(name = "Prestamos", description = "Operaciones relacionadas con la eliminación de un préstamo")
  public ResponseEntity<Void> deleteUser(@PathVariable UUID id){
    userService.deleteUser(id);
    return ResponseEntity.noContent().build();
  }





}
