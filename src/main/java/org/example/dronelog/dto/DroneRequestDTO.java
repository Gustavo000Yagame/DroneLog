package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record DroneRequestDTO(

        @NotBlank(message = "O numero de 'id' do drone, e algo obrigatorio para operaçoes!")
        String identificador,

        @NotBlank(message = "É preciso informar o modelo do drone, segundo | segundo artigo.. MB13-DroneLog!")
        String modelo,

        Integer autonomiaMinutos,

        Boolean disponivel
) {}
