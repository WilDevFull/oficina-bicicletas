package com.oficina.bicicletas.controller;

import com.oficina.bicicletas.dto.OrdemServicoRequestDTO;
import com.oficina.bicicletas.dto.OrdemServicoResponseDTO;
import com.oficina.bicicletas.service.OrdemServicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordens-servico")
@Tag(name = "Ordens de Servico", description = "Ordens de servico (consertos) das bicicletas")
public class OrdemServicoController {

    private final OrdemServicoService ordemServicoService;

    public OrdemServicoController(OrdemServicoService ordemServicoService) {
        this.ordemServicoService = ordemServicoService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as ordens de servico")
    public List<OrdemServicoResponseDTO> listar() {
        return ordemServicoService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma ordem de servico pelo id")
    public OrdemServicoResponseDTO buscarPorId(@PathVariable Long id) {
        return ordemServicoService.buscarPorId(id);
    }

    @GetMapping("/bicicleta/{bicicletaId}")
    @Operation(summary = "Lista o historico de ordens de uma bicicleta")
    public List<OrdemServicoResponseDTO> listarPorBicicleta(@PathVariable Long bicicletaId) {
        return ordemServicoService.listarPorBicicleta(bicicletaId);
    }

    @PostMapping
    @Operation(summary = "Abre uma nova ordem de servico (o valor total e calculado automaticamente)")
    public ResponseEntity<OrdemServicoResponseDTO> criar(@Valid @RequestBody OrdemServicoRequestDTO dto) {
        OrdemServicoResponseDTO criada = ordemServicoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma ordem de servico (inclui mudanca de status)")
    public OrdemServicoResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody OrdemServicoRequestDTO dto) {
        return ordemServicoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui uma ordem de servico")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        ordemServicoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
