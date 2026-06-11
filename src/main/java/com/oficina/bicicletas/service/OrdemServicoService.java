package com.oficina.bicicletas.service;

import com.oficina.bicicletas.dto.OrdemServicoRequestDTO;
import com.oficina.bicicletas.dto.OrdemServicoResponseDTO;
import com.oficina.bicicletas.dto.ServicoResponseDTO;
import com.oficina.bicicletas.exception.BusinessException;
import com.oficina.bicicletas.exception.ResourceNotFoundException;
import com.oficina.bicicletas.model.Bicicleta;
import com.oficina.bicicletas.model.OrdemServico;
import com.oficina.bicicletas.model.Servico;
import com.oficina.bicicletas.model.StatusOrdemServico;
import com.oficina.bicicletas.repository.OrdemServicoRepository;
import com.oficina.bicicletas.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrdemServicoService {

    private final OrdemServicoRepository ordemServicoRepository;
    private final ServicoRepository servicoRepository;
    private final BicicletaService bicicletaService;

    public OrdemServicoService(OrdemServicoRepository ordemServicoRepository,
                               ServicoRepository servicoRepository,
                               BicicletaService bicicletaService) {
        this.ordemServicoRepository = ordemServicoRepository;
        this.servicoRepository = servicoRepository;
        this.bicicletaService = bicicletaService;
    }

    public List<OrdemServicoResponseDTO> listarTodas() {
        return ordemServicoRepository.findAll().stream().map(this::toResponse).toList();
    }

    public OrdemServicoResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public List<OrdemServicoResponseDTO> listarPorBicicleta(Long bicicletaId) {
        bicicletaService.buscarEntidade(bicicletaId);
        return ordemServicoRepository.findByBicicletaId(bicicletaId).stream().map(this::toResponse).toList();
    }

    public OrdemServicoResponseDTO criar(OrdemServicoRequestDTO dto) {
        Bicicleta bicicleta = bicicletaService.buscarEntidade(dto.bicicletaId());
        List<Servico> servicos = buscarServicos(dto.servicoIds());

        OrdemServico ordem = new OrdemServico();
        ordem.setBicicleta(bicicleta);
        ordem.setDescricaoProblema(dto.descricaoProblema());
        ordem.setServicos(servicos);
        ordem.setDataAbertura(LocalDate.now());
        ordem.setStatus(StatusOrdemServico.ABERTA);
        ordem.setValorTotal(calcularValorTotal(servicos)); // REGRA DE NEGOCIO

        return toResponse(ordemServicoRepository.save(ordem));
    }

    public OrdemServicoResponseDTO atualizar(Long id, OrdemServicoRequestDTO dto) {
        OrdemServico ordem = buscarEntidade(id);
        Bicicleta bicicleta = bicicletaService.buscarEntidade(dto.bicicletaId());
        List<Servico> servicos = buscarServicos(dto.servicoIds());

        ordem.setBicicleta(bicicleta);
        ordem.setDescricaoProblema(dto.descricaoProblema());
        ordem.setServicos(servicos);
        ordem.setValorTotal(calcularValorTotal(servicos));

        if (dto.status() != null) {
            aplicarStatus(ordem, dto.status());
        }

        return toResponse(ordemServicoRepository.save(ordem));
    }

    public void excluir(Long id) {
        OrdemServico ordem = buscarEntidade(id);
        ordemServicoRepository.delete(ordem);
    }

    public OrdemServico buscarEntidade(Long id) {
        return ordemServicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de servico nao encontrada com id " + id));
    }

    // ---------- regras de negocio / metodos auxiliares ----------

    private List<Servico> buscarServicos(List<Long> ids) {
        List<Servico> servicos = servicoRepository.findAllById(ids);
        if (servicos.size() != ids.stream().distinct().count()) {
            throw new BusinessException("Um ou mais servicos informados nao existem.");
        }
        return servicos;
    }

    // REGRA DE NEGOCIO: o valor total e a soma dos precos dos servicos escolhidos.
    private BigDecimal calcularValorTotal(List<Servico> servicos) {
        return servicos.stream()
                .map(Servico::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // REGRA DE NEGOCIO: ao concluir, registra a data de conclusao automaticamente.
    private void aplicarStatus(OrdemServico ordem, StatusOrdemServico novoStatus) {
        if (novoStatus == StatusOrdemServico.CONCLUIDA) {
            ordem.setDataConclusao(LocalDate.now());
        }
        ordem.setStatus(novoStatus);
    }

    // ---------- conversao Entidade -> DTO ----------

    private OrdemServicoResponseDTO toResponse(OrdemServico ordem) {
        List<ServicoResponseDTO> servicos = ordem.getServicos().stream()
                .map(s -> new ServicoResponseDTO(s.getId(), s.getNome(), s.getDescricao(), s.getPreco()))
                .toList();

        Bicicleta bicicleta = ordem.getBicicleta();
        String clienteNome = (bicicleta.getCliente() != null) ? bicicleta.getCliente().getNome() : null;

        return new OrdemServicoResponseDTO(
                ordem.getId(),
                ordem.getDataAbertura(),
                ordem.getDataConclusao(),
                ordem.getStatus(),
                ordem.getDescricaoProblema(),
                ordem.getValorTotal(),
                bicicleta.getId(),
                bicicleta.getModelo(),
                clienteNome,
                servicos
        );
    }
}
