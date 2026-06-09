package org.example.dronelog.service;

import lombok.RequiredArgsConstructor;
import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.repository.PilotoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PilotoService {

    private final PilotoRepository pilotoRepository;

    private PilotoResponseDTO convertParaResponse(Piloto piloto) {
        return new PilotoResponseDTO(
                piloto.getIdPiloto(),
                piloto.getNome(),
                piloto.getRegistroAnac(),
                piloto.getEmail(),
                piloto.getAtivo()
        );
    }

    //TODO: colocar construtor para chamar métodos.

    public List<PilotoResponseDTO> listar(String nome) {
        return pilotoRepository.findAll()
                .stream()
                .map(this::convertParaResponse)
                .toList();
    }

    public PilotoResponseDTO buscarPorId(Long id) {
        Piloto piloto = buscarPiloto(id);
        return convertParaResponse(piloto);
    }

    public PilotoResponseDTO cadastrar(PilotoRequestDTO dto) {
        Piloto piloto = new Piloto();

        piloto.setIdPiloto(dto.idPiloto());
        piloto.setNome(dto.nome());
        piloto.setAtivo(dto.ativo());
        piloto.setEmail(dto.email());
        piloto.setRegistroAnac(dto.registroAnac());

        // TODO: transportar os dados recebidos para a entidade.

        return convertParaResponse(pilotoRepository.save(piloto));
    }

    public PilotoResponseDTO atualizar(Long id, PilotoRequestDTO dto) {
        Piloto piloto = buscarPiloto(id);

        piloto.setIdPiloto(dto.idPiloto());
        piloto.setNome(dto.nome());
        piloto.setAtivo(dto.ativo());
        piloto.setRegistroAnac(dto.registroAnac());
        piloto.setMissoes(piloto.getMissoes());

        // TODO: atualizar os campos corretos sem criar outro registro.

        return convertParaResponse(pilotoRepository.save(piloto));
    }

    public void deletar(Long id) {
        Piloto piloto = buscarPiloto(id);

        // TODO: decidir como tratar pilotos com missões vinculadas.
        pilotoRepository.delete(piloto);
    }

    public Piloto buscarPiloto(Long id) {
        //TODO: fazer o return.
        return null;
    }
}
