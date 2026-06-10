package org.example.dronelog.service;

import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.repository.MissaoVooRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MissaoVooService {

    private final MissaoVooRepository missaoVooRepository;
    private final PilotoService pilotoService;

    private MissaoVooResponseDTO convertParaResponse(MissaoVoo missaoVoo){
        return new MissaoVooResponseDTO(
                missaoVoo.getIdMissao(),
                missaoVoo.getTitulo(),
                missaoVoo.getLocalOperacao(),
                missaoVoo.getDataPrevista(),
                missaoVoo.getAreaMapeadaKm2(),
                missaoVoo.getPiloto().getNome(),
                missaoVoo.getDrone().getIdentificador()
        );
    }

    public List<MissaoVooResponseDTO> listar(StatusMissao status, String localOperacao, LocalDate dataPrevista) {
        // TODO: construir a listagem e os filtros necessários.
        return List.of();
    }

    public MissaoVooResponseDTO buscarPorId(Long id) {
        MissaoVoo missaoVoo = buscarMissao(id);
                return convertParaResponse(missaoVoo);
    }

    public MissaoVooResponseDTO cadastrar(MissaoVooRequestDTO dto) {
        MissaoVoo missaoVoo = new MissaoVoo();

        missaoVoo.setIdMissao(dto.idMissao());
        missaoVoo.setTitulo(dto.titulo());
        missaoVoo.setLocalOperacao(dto.localOperacao());
        missaoVoo.setDataPrevista(dto.dataPrevista());
        missaoVoo.setAreaMapeadaKm2(dto.areaMapeadaKm2());

        return convertParaResponse(missaoVooRepository.save(missaoVoo));
    }

    public MissaoVooResponseDTO atualizar(Long id, MissaoVooRequestDTO dto) {
        MissaoVoo missaoVoo = new MissaoVoo();

        missaoVoo.setIdMissao(dto.idMissao());
        missaoVoo.setTitulo(dto.titulo());
        missaoVoo.setLocalOperacao(dto.localOperacao());
        missaoVoo.setDataPrevista(dto.dataPrevista());
        missaoVoo.setAreaMapeadaKm2(dto.areaMapeadaKm2());

        return convertParaResponse(missaoVooRepository.save(missaoVoo));
    }

    public void deletar(Long id) {
        MissaoVoo missaoVoo = buscarMissao(id);
        missaoVooRepository.delete(missaoVoo);
    }

    private MissaoVoo buscarMissao(Long id) {
        return missaoVooRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão de voo não encontrada."));
    }

    public PilotoService getPilotoService() {
        return pilotoService;
    }
}
