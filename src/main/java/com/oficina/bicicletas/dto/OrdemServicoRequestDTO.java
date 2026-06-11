package com.oficina.bicicletas.dto;

import com.oficina.bicicletas.model.StatusOrdemServico;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * DTO de ENTRADA da Ordem de Servico.
 * Recebemos apenas os IDs (da bicicleta e dos servicos), nao os objetos inteiros.
 * O campo "status" e opcional e usado principalmente na atualizacao (PUT).
 */
public record OrdemServicoRequestDTO(
        @NotNull(message = "O id da bicicleta e obrigatorio")
        Long bicicletaId,

        String descricaoProblema,

        StatusOrdemServico status,

        @NotEmpty(message = "Selecione ao menos um servico")
        List<Long> servicoIds
) {}
