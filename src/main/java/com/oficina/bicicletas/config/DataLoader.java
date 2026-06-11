package com.oficina.bicicletas.config;

import com.oficina.bicicletas.model.Bicicleta;
import com.oficina.bicicletas.model.Cliente;
import com.oficina.bicicletas.model.OrdemServico;
import com.oficina.bicicletas.model.Servico;
import com.oficina.bicicletas.model.StatusOrdemServico;
import com.oficina.bicicletas.repository.BicicletaRepository;
import com.oficina.bicicletas.repository.ClienteRepository;
import com.oficina.bicicletas.repository.OrdemServicoRepository;
import com.oficina.bicicletas.repository.ServicoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Carrega dados de exemplo quando a aplicacao sobe (apenas se o banco estiver vazio).
 * Util porque o H2 e em memoria: a cada reinicio o banco comeca zerado.
 * CommandLineRunner roda automaticamente assim que o Spring termina de iniciar.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final ClienteRepository clienteRepository;
    private final BicicletaRepository bicicletaRepository;
    private final ServicoRepository servicoRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public DataLoader(ClienteRepository clienteRepository,
                      BicicletaRepository bicicletaRepository,
                      ServicoRepository servicoRepository,
                      OrdemServicoRepository ordemServicoRepository) {
        this.clienteRepository = clienteRepository;
        this.bicicletaRepository = bicicletaRepository;
        this.servicoRepository = servicoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Override
    public void run(String... args) {
        if (clienteRepository.count() > 0) {
            return; // ja existem dados, nao duplica
        }

        // ----- Clientes -----
        Cliente joao = clienteRepository.save(
                new Cliente("Joao da Silva", "12345678901", "(81) 99999-0001", "joao@email.com"));
        Cliente maria = clienteRepository.save(
                new Cliente("Maria Souza", "98765432100", "(81) 99999-0002", "maria@email.com"));

        // ----- Bicicletas (cada uma pertence a um cliente: relacionamento 1 -> N) -----
        Bicicleta caloi = bicicletaRepository.save(
                new Bicicleta("Caloi", "Elite Carbon", "Preta", 29, "SN-001", joao));
        bicicletaRepository.save(
                new Bicicleta("Cannondale", "Trail 8", "Verde", 29, "SN-002", maria));

        // ----- Servicos do catalogo -----
        // "Revisao completa" fica so no catalogo; "freio" e "pneu" entram na ordem de exemplo abaixo.
        servicoRepository.save(
                new Servico("Revisao completa", "Revisao geral da bicicleta", new BigDecimal("150.00")));
        Servico freio = servicoRepository.save(
                new Servico("Ajuste de freio", "Regulagem e teste dos freios", new BigDecimal("40.00")));
        Servico pneu = servicoRepository.save(
                new Servico("Troca de pneu", "Substituicao de pneu/camara", new BigDecimal("60.00")));

        // ----- Ordem de servico de exemplo (N -> N com Servico) -----
        OrdemServico ordem = new OrdemServico();
        ordem.setBicicleta(caloi);
        ordem.setDescricaoProblema("Freio dianteiro frouxo e pneu traseiro careca");
        ordem.setServicos(List.of(freio, pneu));
        ordem.setDataAbertura(LocalDate.now());
        ordem.setStatus(StatusOrdemServico.ABERTA);
        ordem.setValorTotal(freio.getPreco().add(pneu.getPreco())); // 40 + 60 = 100
        ordemServicoRepository.save(ordem);
    }
}
