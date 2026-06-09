package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

//TODO: transformar em entidade e colocar métodos de acesso.
@Entity
@Getter @Setter
@NoArgsConstructor
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPiloto;

    //TODO: colocar atributos: nome, registroAnac, email, ativo(boolean)
    private String nome;

    private String registroAnac;

    private String email;

    private Boolean ativo;

    // TODO: revisar a ligação com os registros que dependem deste piloto.
    @OneToMany(mappedBy = "piloto")
    private List<MissaoVoo> missoes = new ArrayList<>();

}
