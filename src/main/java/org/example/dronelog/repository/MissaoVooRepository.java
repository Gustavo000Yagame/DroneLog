package org.example.dronelog.repository;

import org.example.dronelog.model.MissaoVoo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MissaoVooRepository extends JpaRepository<MissaoVoo, Long> {
    List<MissaoVoo> findByMissaoVooMissaoVooStatus(Boolean status);
    List<MissaoVoo> findByMissaoVooMissaoVooLocal(String localOperacao);
    List<MissaoVoo> findByMissaoVooMissaoVooDataPrevista(LocalDate dataPrevista);
    // TODO: definir as consultas necessárias para acompanhamento das missões.
}
