package org.example.dronelog.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(

        @NotNull(message = "O numero 'id' da missão e necessario")
        @Positive(message = "O numero da missão deve ser posivo | ex 1, 2, 5, 76...")
        Long idMissao,

        @NotBlank(message = "O titulo da missao e obrigatorio | Segundo ART.2B4-DroneLog")
        String titulo,

        @NotBlank(message = "Erro.. 'o local de missão é obrigatorio.'")
        String localOperacao,

        LocalDate dataPrevista,

        @DecimalMin(value = "5", message = "A Area minima mapeada tem que ser de 5km2")
        @DecimalMax(value = "10000", message = "Vc ultrapassou o limite de 10km2")
        Double areaMapeadaKm2,

        StatusMissao status,

        @NotNull(message = "O id do piloto e necessario!!")
        @Positive(message = "O numero 'id' do piloto deve ser posivo | ex 1, 2, 5, 76...")
        Long pilotoId,

        @NotNull(message = "O id do drone e necessario!!")
        @Positive(message = "O numero 'id' do drone deve ser posivo | ex 1, 2, 5, 76...")
        Long droneId
) {}
