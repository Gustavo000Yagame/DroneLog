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
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPiloto;

    @Column(nullable = false, length = 100)
    private String nome;

    private String registroAnac;

    private String email;

    @Column(nullable = false)
    private Boolean ativo;

    @OneToMany(mappedBy = "piloto", cascade = CascadeType.ALL)
    private List<MissaoVoo> missoes = new ArrayList<>();

}
