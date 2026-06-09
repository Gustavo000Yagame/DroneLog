package org.example.dronelog.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(
        //TODO: pedir atributos para criar registro.

        @NotNull(message = "O id da missão e necessario")
        Long idMissao,
        @NotBlank(message = "O titulo da missao e obrigatorio")
        String titulo,
        @NotBlank(message = "O local da operação e necessario!!")
        String localOperacao,

        LocalDate dataPrevista,

        @DecimalMin(value = "5", message = "Area minima mapeada tem que ser de 5km2")
        @DecimalMax(value = "10000", message = "Vc ultrapassou o limite de 10km2")
        Double areaMapeadaKm2,

        StatusMissao status,

        @NotNull(message = "O id do piloto e necessario!!")
        Long pilotoId,

        @NotNull(message = "O id do drone e necessario!!")
        Long droneId
) {}
