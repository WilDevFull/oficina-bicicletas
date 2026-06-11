package com.oficina.bicicletas.repository;

import com.oficina.bicicletas.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository<Servico, Long> {
}
