package com.oficina.bicicletas.service;

import com.oficina.bicicletas.dto.ServicoRequestDTO;
import com.oficina.bicicletas.dto.ServicoResponseDTO;
import com.oficina.bicicletas.exception.ResourceNotFoundException;
import com.oficina.bicicletas.model.Servico;
import com.oficina.bicicletas.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    public List<ServicoResponseDTO> listarTodos() {
        return servicoRepository.findAll().stream().map(this::toResponse).toList();
    }

    public ServicoResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ServicoResponseDTO criar(ServicoRequestDTO dto) {
        Servico servico = new Servico(dto.nome(), dto.descricao(), dto.preco());
        return toResponse(servicoRepository.save(servico));
    }

    public ServicoResponseDTO atualizar(Long id, ServicoRequestDTO dto) {
        Servico servico = buscarEntidade(id);
        servico.setNome(dto.nome());
        servico.setDescricao(dto.descricao());
        servico.setPreco(dto.preco());
        return toResponse(servicoRepository.save(servico));
    }

    public void excluir(Long id) {
        Servico servico = buscarEntidade(id);
        servicoRepository.delete(servico);
    }

    public Servico buscarEntidade(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servico nao encontrado com id " + id));
    }

    private ServicoResponseDTO toResponse(Servico s) {
        return new ServicoResponseDTO(s.getId(), s.getNome(), s.getDescricao(), s.getPreco());
    }
}
