package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.DroneRequestDTO;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.service.PilotoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Pilotos", description = "Rotas para gerenciamento de pilotos")
@RestController
@RequestMapping("/pilotos")
@RequiredArgsConstructor
public class PilotoController {

    private final PilotoService pilotoService;

    @Operation(summary = "Lista todos os Pilotos")
    @GetMapping
    public List<PilotoResponseDTO> listar(@RequestParam(required = false) String nome) {
        return pilotoService.listar(nome);
    }

    @Operation(summary = "Atualizar piloto por id")
    @PutMapping("/{id}")
    public PilotoResponseDTO atualizar(@PathVariable Long id, @RequestBody PilotoRequestDTO dto) {
        return pilotoService.atualizar(id, dto);
    }

    @Operation(summary = "deletar piloto por id")
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pilotoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "cadastrar um novo piloto")
    @PostMapping
    public PilotoResponseDTO cadastrar(@Valid @RequestBody PilotoRequestDTO dto) {
        return pilotoService.cadastrar(dto);
    }
}
