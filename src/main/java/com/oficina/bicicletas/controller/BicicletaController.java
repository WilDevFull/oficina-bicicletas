package com.oficina.bicicletas.controller;

import com.oficina.bicicletas.dto.BicicletaRequestDTO;
import com.oficina.bicicletas.dto.BicicletaResponseDTO;
import com.oficina.bicicletas.service.BicicletaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bicicletas")
@Tag(name = "Bicicletas", description = "Bicicletas pertencentes aos clientes")
public class BicicletaController {

    private final BicicletaService bicicletaService;

    public BicicletaController(BicicletaService bicicletaService) {
        this.bicicletaService = bicicletaService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as bicicletas")
    public List<BicicletaResponseDTO> listar() {
        return bicicletaService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma bicicleta pelo id")
    public BicicletaResponseDTO buscarPorId(@PathVariable Long id) {
        return bicicletaService.buscarPorId(id);
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Lista as bicicletas de um cliente especifico")
    public List<BicicletaResponseDTO> listarPorCliente(@PathVariable Long clienteId) {
        return bicicletaService.listarPorCliente(clienteId);
    }

    @PostMapping
    @Operation(summary = "Cadastra uma nova bicicleta para um cliente")
    public ResponseEntity<BicicletaResponseDTO> criar(@Valid @RequestBody BicicletaRequestDTO dto) {
        BicicletaResponseDTO criada = bicicletaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma bicicleta existente")
    public BicicletaResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody BicicletaRequestDTO dto) {
        return bicicletaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui uma bicicleta")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        bicicletaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
