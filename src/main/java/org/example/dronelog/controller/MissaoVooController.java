package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.service.MissaoVooService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Missao", description = "Rotas para gerenciamento das missoes")
@RestController
@RequestMapping("/missoes")
@RequiredArgsConstructor
public class MissaoVooController {

    private final MissaoVooService missaoVooService;

    @Operation(summary = "Lista todos as missoes")
    @GetMapping
    public List<MissaoVooResponseDTO> listar(
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false) String localOperacao,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataPrevista
    ) {
        return missaoVooService.listar(status, localOperacao, dataPrevista);
    }

    @Operation(summary = "buscar missao por id")
    @GetMapping("/buscar/{id}")
    public MissaoVooResponseDTO buscarPorId(@PathVariable Long id) {
        return missaoVooService.buscarPorId(id);
    }

    @Operation(summary = "cadastrar uma nova missoes")
    @PostMapping
    public MissaoVooResponseDTO cadastrar(@Valid @RequestBody MissaoVooRequestDTO dto) {
        return missaoVooService.cadastrar(dto);
    }

    @Operation(summary = "atualizar uma missao expecifica")
    @PutMapping("/atualizar/{id}")
    public MissaoVooResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody MissaoVooRequestDTO dto) {
        return missaoVooService.atualizar(id, dto);
    }

    @Operation(summary = "deletar uma missao pelo id")
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}
