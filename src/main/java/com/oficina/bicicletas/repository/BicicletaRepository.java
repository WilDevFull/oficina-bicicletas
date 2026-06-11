package com.oficina.bicicletas.repository;

import com.oficina.bicicletas.model.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {
    List<Bicicleta> findByClienteId(Long clienteId);
}
