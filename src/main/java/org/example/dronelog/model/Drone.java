package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Drone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDrone;

    @Column(nullable = false)
    private String identificador;

    @Column(length = 100, nullable = false)
    private String modelo;

    private Integer autonomiaMinutos;

    private Boolean disponivel;

    @OneToMany(mappedBy = "drone", cascade = CascadeType.ALL)
    private List<MissaoVoo> missoes = new ArrayList<>();

}
