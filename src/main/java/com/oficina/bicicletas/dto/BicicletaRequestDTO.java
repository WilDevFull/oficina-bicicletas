package com.oficina.bicicletas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de ENTRADA da Bicicleta.
 * Repare que recebemos apenas "clienteId" (um numero), e nao um objeto Cliente inteiro.
 */
public record BicicletaRequestDTO(
        @NotBlank(message = "A marca e obrigatoria")
        String marca,

        @NotBlank(message = "O modelo e obrigatorio")
        String modelo,

        String cor,

        Integer aro,

        String numeroSerie,

        @NotNull(message = "O id do cliente e obrigatorio")
        Long clienteId
) {}
