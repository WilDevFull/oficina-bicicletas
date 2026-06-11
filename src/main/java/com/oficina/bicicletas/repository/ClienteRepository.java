package com.oficina.bicicletas.repository;

import com.oficina.bicicletas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repositorio do Cliente.
 * Ao estender JpaRepository, ganhamos de graca: save, findById, findAll, delete...
 * Tambem podemos declarar consultas so pelo nome do metodo (o Spring implementa).
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByCpf(String cpf);
    Optional<Cliente> findByCpf(String cpf);
}
