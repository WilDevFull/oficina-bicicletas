package com.oficina.bicicletas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

/**
 * DTO de ENTRADA do Servico.
 */
public record ServicoRequestDTO(
        @NotBlank(message = "O nome do servico e obrigatorio")
        String nome,

        String descricao,

        @NotNull(message = "O preco e obrigatorio")
        @Positive(message = "O preco deve ser maior que zero")
        BigDecimal preco
) {}
