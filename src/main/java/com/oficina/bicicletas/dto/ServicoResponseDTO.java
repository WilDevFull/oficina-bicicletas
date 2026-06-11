package com.oficina.bicicletas.dto;

import java.math.BigDecimal;

/**
 * DTO de SAIDA do Servico.
 */
public record ServicoResponseDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco
) {}
