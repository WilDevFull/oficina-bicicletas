package com.oficina.bicicletas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de ENTRADA do Cliente: o que a API aceita receber ao cadastrar/atualizar.
 * Observe que NAO expomos a lista de bicicletas nem o id aqui -- isso e
 * justamente a separacao entre "o que entra" e a entidade interna.
 *
 * Um 'record' e uma forma curta de criar uma classe so para carregar dados.
 */
public record ClienteRequestDTO(
        @NotBlank(message = "O nome e obrigatorio")
        String nome,

        @NotBlank(message = "O CPF e obrigatorio")
        @Size(min = 11, max = 11, message = "O CPF deve ter 11 digitos")
        String cpf,

        String telefone,

        @Email(message = "E-mail invalido")
        String email
) {}
