package com.oficina.bicicletas.dto;

import com.oficina.bicicletas.model.StatusOrdemServico;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO de SAIDA da Ordem de Servico, com os dados ja prontos para o frontend:
 * inclui o valor total calculado e a lista de servicos.
 */
public record OrdemServicoResponseDTO(
        Long id,
        LocalDate dataAbertura,
        LocalDate dataConclusao,
        StatusOrdemServico status,
        String descricaoProblema,
        BigDecimal valorTotal,
        Long bicicletaId,
        String bicicletaModelo,
        String clienteNome,
        List<ServicoResponseDTO> servicos
) {}
