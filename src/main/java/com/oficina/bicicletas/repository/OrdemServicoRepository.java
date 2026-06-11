package com.oficina.bicicletas.repository;

import com.oficina.bicicletas.model.OrdemServico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {
    List<OrdemServico> findByBicicletaId(Long bicicletaId);
}
