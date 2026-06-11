package com.oficina.bicicletas.service;

import com.oficina.bicicletas.dto.BicicletaResponseDTO;
import com.oficina.bicicletas.dto.ClienteRequestDTO;
import com.oficina.bicicletas.dto.ClienteResponseDTO;
import com.oficina.bicicletas.exception.BusinessException;
import com.oficina.bicicletas.exception.ResourceNotFoundException;
import com.oficina.bicicletas.model.Cliente;
import com.oficina.bicicletas.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de SERVICO: aqui ficam as regras de negocio e a conversao
 * entre Entidade <-> DTO. O controlador nunca fala direto com o banco.
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    // Injecao por construtor: o Spring entrega o repositorio pronto.
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ClienteResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        // REGRA DE NEGOCIO: nao permitir CPF duplicado.
        if (clienteRepository.existsByCpf(dto.cpf())) {
            throw new BusinessException("Ja existe um cliente com o CPF informado.");
        }
        Cliente cliente = new Cliente(dto.nome(), dto.cpf(), dto.telefone(), dto.email());
        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente cliente = buscarEntidade(id);
        // Se mudou o CPF, garante que o novo nao pertence a outro cliente.
        if (!cliente.getCpf().equals(dto.cpf()) && clienteRepository.existsByCpf(dto.cpf())) {
            throw new BusinessException("Ja existe outro cliente com o CPF informado.");
        }
        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setTelefone(dto.telefone());
        cliente.setEmail(dto.email());
        return toResponse(clienteRepository.save(cliente));
    }

    public void excluir(Long id) {
        Cliente cliente = buscarEntidade(id);
        clienteRepository.delete(cliente);
    }

    // Metodo auxiliar reutilizado por outros servicos para buscar a entidade real.
    public Cliente buscarEntidade(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com id " + id));
    }

    // Conversao Entidade -> DTO de saida.
    private ClienteResponseDTO toResponse(Cliente cliente) {
        List<BicicletaResponseDTO> bicicletas = cliente.getBicicletas().stream()
                .map(b -> new BicicletaResponseDTO(
                        b.getId(), b.getMarca(), b.getModelo(), b.getCor(),
                        b.getAro(), b.getNumeroSerie(),
                        cliente.getId(), cliente.getNome()))
                .toList();
        return new ClienteResponseDTO(
                cliente.getId(), cliente.getNome(), cliente.getCpf(),
                cliente.getTelefone(), cliente.getEmail(), bicicletas);
    }
}
