package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;

public record DroneRequestDTO(

        @NotBlank(message = "O indentificador é obrigatorio!")
        String identificador,

        @NotBlank(message = "É preciso informar o modelo!")
        String modelo,

        Integer autonomiaMinutos,

        Boolean disponivel
) {}
