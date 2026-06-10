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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMissao;

    @Column(nullable = false, length = 320)
    private String titulo;

    @Column(nullable = false, length = 500)
    private String localOperacao;

    @Column(nullable = false)
    private LocalDate dataPrevista;

    private Double areaMapeadaKm2;

    @Enumerated(EnumType.STRING)
    private StatusMissao status;

    @ManyToOne
    @JoinColumn(name = "pilotoId")
    private Piloto piloto;

    @ManyToOne
    @JoinColumn(name = "droneId")
    private Drone drone;

}
