package com.dafersoft.restaurante.restaurante.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dafersoft.restaurante.restaurante.dtos.SedeRequestDTO;
import com.dafersoft.restaurante.restaurante.dtos.SedeResponseDTO;
import com.dafersoft.restaurante.restaurante.services.SedeService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/sedes")
public class SedeController {
    
    private final SedeService sedeService;

    public SedeController(SedeService sedeService){
        this.sedeService=sedeService;
    }

    // EndPoint para Crear una nueva sede
    @PostMapping
    public ResponseEntity<SedeResponseDTO> CrearNuevaSede(@Valid @RequestBody SedeRequestDTO sedeRequestDTO){
        SedeResponseDTO nuevaSede = sedeService.CrearSede(sedeRequestDTO);
        return new ResponseEntity<>(nuevaSede, HttpStatus.CREATED);
    }

    // EndPoint para Leer todas las sede
    @GetMapping
    public ResponseEntity<List<SedeResponseDTO>> ObtenerSedes(){
        List<SedeResponseDTO> sedes= sedeService.ObtenerTodasLasSedes();
        return ResponseEntity.ok(sedes);
    }

    // El {id} en la url es una variable de ruta
    @GetMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ObtenerSedePorId(@PathVariable Integer id){
        // 1. @PathVariable extrae el valor de  {id} de la URL
        SedeResponseDTO sede = sedeService.ObtenerSedePorId(id);
        return ResponseEntity.ok(sede);
    }

    // Editar
    @PutMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ActualizarSede(@PathVariable Integer id, @Valid @RequestBody SedeRequestDTO sedeRequestDTO){
        SedeResponseDTO sedeActualizada = sedeService.ActualizarSede(id, sedeRequestDTO);
        return ResponseEntity.ok(sedeActualizada);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> EliminarSede(@PathVariable Integer id){
        sedeService.EliminarSede(id);
        // 1. El codigo 204 Not Content es el estandar para una eliminacion exitosa
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/hola")
    public String decirHola() {
        return "El servidor del restaurante esta funcionando!";
    }
    
}
