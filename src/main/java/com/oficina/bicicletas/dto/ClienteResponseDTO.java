package com.oficina.bicicletas.dto;

import java.util.List;

/**
 * DTO de SAIDA do Cliente: o formato limpo que a API devolve.
 * Inclui as bicicletas em formato resumido, sem causar loops infinitos.
 */
public record ClienteResponseDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        String email,
        List<BicicletaResponseDTO> bicicletas
) {}
