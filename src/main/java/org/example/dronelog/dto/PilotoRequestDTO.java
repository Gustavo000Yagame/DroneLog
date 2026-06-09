package org.example.dronelog.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PilotoRequestDTO(
        //TODO: colocar atributos que serão requisitados para registro.

        @NotNull(message = "O id do piloto não deve ficar vazio")
        Long idPiloto,

        @NotBlank(message = "O nome do piloto e algo obrigatorio!")
        String nome,

        @NotBlank(message = "O registroAnac do piloto e algo obrigatorio!")
        String registroAnac,

        @Email(message = "Email invalido!!")
        @NotBlank(message = "O email e obrigatorio!")
        String email,

        Boolean ativo
) {}
