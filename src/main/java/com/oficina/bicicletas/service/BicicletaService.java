package com.oficina.bicicletas.service;

import com.oficina.bicicletas.dto.BicicletaRequestDTO;
import com.oficina.bicicletas.dto.BicicletaResponseDTO;
import com.oficina.bicicletas.exception.ResourceNotFoundException;
import com.oficina.bicicletas.model.Bicicleta;
import com.oficina.bicicletas.model.Cliente;
import com.oficina.bicicletas.repository.BicicletaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BicicletaService {

    private final BicicletaRepository bicicletaRepository;
    private final ClienteService clienteService;

    public BicicletaService(BicicletaRepository bicicletaRepository, ClienteService clienteService) {
        this.bicicletaRepository = bicicletaRepository;
        this.clienteService = clienteService;
    }

    public List<BicicletaResponseDTO> listarTodas() {
        return bicicletaRepository.findAll().stream().map(this::toResponse).toList();
    }

    public BicicletaResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public List<BicicletaResponseDTO> listarPorCliente(Long clienteId) {
        clienteService.buscarEntidade(clienteId); // valida se o cliente existe
        return bicicletaRepository.findByClienteId(clienteId).stream().map(this::toResponse).toList();
    }

    public BicicletaResponseDTO criar(BicicletaRequestDTO dto) {
        // REGRA DE NEGOCIO: a bicicleta precisa pertencer a um cliente existente.
        Cliente cliente = clienteService.buscarEntidade(dto.clienteId());
        Bicicleta bicicleta = new Bicicleta(
                dto.marca(), dto.modelo(), dto.cor(), dto.aro(), dto.numeroSerie(), cliente);
        return toResponse(bicicletaRepository.save(bicicleta));
    }

    public BicicletaResponseDTO atualizar(Long id, BicicletaRequestDTO dto) {
        Bicicleta bicicleta = buscarEntidade(id);
        Cliente cliente = clienteService.buscarEntidade(dto.clienteId());
        bicicleta.setMarca(dto.marca());
        bicicleta.setModelo(dto.modelo());
        bicicleta.setCor(dto.cor());
        bicicleta.setAro(dto.aro());
        bicicleta.setNumeroSerie(dto.numeroSerie());
        bicicleta.setCliente(cliente);
        return toResponse(bicicletaRepository.save(bicicleta));
    }

    public void excluir(Long id) {
        Bicicleta bicicleta = buscarEntidade(id);
        bicicletaRepository.delete(bicicleta);
    }

    public Bicicleta buscarEntidade(Long id) {
        return bicicletaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bicicleta nao encontrada com id " + id));
    }

    private BicicletaResponseDTO toResponse(Bicicleta b) {
        return new BicicletaResponseDTO(
                b.getId(), b.getMarca(), b.getModelo(), b.getCor(),
                b.getAro(), b.getNumeroSerie(),
                b.getCliente().getId(), b.getCliente().getNome());
    }
}
