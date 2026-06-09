package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter @Setter
@NoArgsConstructor
public class MissaoVoo {

    //TODO: garantir integridade de PK para os registros da entidade.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMissao;

    private String titulo;

    private String localOperacao;

    private LocalDate dataPrevista;

    private Double areaMapeadaKm2;

    @Enumerated(EnumType.STRING)
    private StatusMissao status;

    // TODO: relacionar corretamente com o responsável pela operação.
    @ManyToOne
    @JoinColumn(name = "pilotoId")
    private Piloto piloto;

    @ManyToOne
    @JoinColumn(name = "droneId")
    private Drone drone;

    // TODO: relacionar corretamente com o equipamento/drone utilizado.

    // TODO: completar os métodos de acesso necessários para uso nas camadas da API.
}
