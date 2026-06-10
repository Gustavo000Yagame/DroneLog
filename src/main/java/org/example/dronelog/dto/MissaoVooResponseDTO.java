package org.example.dronelog.dto;

import java.time.LocalDate;

public record MissaoVooResponseDTO(
        Long idMissao,
        String titulo,
        String localOperacao,
        LocalDate dataPrevista,
        Double areaMapeadaKm2,
        String pilotoNome,
        String droneIdentificador
){}
