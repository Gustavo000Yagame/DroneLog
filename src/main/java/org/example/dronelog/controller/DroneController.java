package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.DroneRequestDTO;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.service.DroneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Drones", description = "Rotas para gerenciamento de drones")
@RestController
@RequestMapping("/drones")
@RequiredArgsConstructor
public class DroneController {

    private final DroneService droneService;

    @Operation(summary = "Lista todos os drones")
    @GetMapping
    public List<DroneResponseDTO> listar(@RequestParam(required = false) Boolean disponivel) {
        return droneService.listar(disponivel);
    }

    @Operation(summary = "Simples metodo para buscar drone por id")
    @GetMapping("/{id}")
    public DroneResponseDTO buscarPorId(@PathVariable Long id) {
        return droneService.buscarPorId(id);
    }

    @Operation(summary = "metodo para cadastrar um novo drone")
    @PostMapping
    public DroneResponseDTO cadastrar(@Valid @RequestBody DroneRequestDTO dto) {
        return droneService.cadastrar(dto);
    }

    @Operation(summary = "metodo para atualizar um drone pelo id")
    @PutMapping("/{id}")
    public DroneResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody DroneRequestDTO dto) {
        return droneService.atualizar(id, dto);
    }

    @Operation(summary = "metodo para deletar um drone expecifico")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        droneService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
