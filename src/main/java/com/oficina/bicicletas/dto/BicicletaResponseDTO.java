package com.oficina.bicicletas.dto;

/**
 * DTO de SAIDA da Bicicleta. Traz o id e o nome do cliente (achatado),
 * em vez do objeto Cliente completo.
 */
public record BicicletaResponseDTO(
        Long id,
        String marca,
        String modelo,
        String cor,
        Integer aro,
        String numeroSerie,
        Long clienteId,
        String clienteNome
) {}
