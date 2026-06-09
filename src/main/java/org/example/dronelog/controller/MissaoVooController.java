package org.example.dronelog.controller;

import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.service.MissaoVooService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/missoes")
@RequiredArgsConstructor
public class MissaoVooController {

    private final MissaoVooService missaoVooService;

    @GetMapping
    public List<MissaoVooResponseDTO> listar(
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false) String localOperacao,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataPrevista
    ) {
        // TODO: ligar a rota à lógica de consulta das missões.
        return missaoVooService.listar(status, localOperacao, dataPrevista);
    }

    @GetMapping("/{id}")
    public MissaoVooResponseDTO buscarPorId(@PathVariable Long id) {
        // TODO: buscar uma missão específica.
        return missaoVooService.buscarPorId(id);
    }

    @PostMapping
    public MissaoVooResponseDTO cadastrar(@RequestBody MissaoVooRequestDTO dto) {
        // TODO: registrar a missão considerando os vínculos necessários.
        return missaoVooService.cadastrar(dto);
    }

    @PutMapping("/atualizar/{id}")
    public MissaoVooResponseDTO atualizar(@PathVariable Long id, @RequestBody MissaoVooRequestDTO dto) {
        // TODO: atualizar uma missão já cadastrada.
        return missaoVooService.atualizar(id, dto);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        // TODO: remover uma missão quando for permitido.
        return ResponseEntity.noContent().build();
    }
}
