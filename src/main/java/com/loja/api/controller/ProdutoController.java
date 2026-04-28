package com.loja.api.controller;

import com.loja.api.dto.ProdutoDTO;
import com.loja.api.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Camada de Controle: Aqui é onde a API recebe as chamadas externas.
 */
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    // Criar produto -> POST /produtos
    @PostMapping
    public ResponseEntity<ProdutoDTO> criar(@Valid @RequestBody ProdutoDTO dto) {
        ProdutoDTO salvo = service.salvar(dto);
        return new ResponseEntity<>(salvo, HttpStatus.CREATED);
    }

    // Listar produtos -> GET /produtos
    // Suporta filtros: /produtos?nome=Notebook ou /produtos?precoMin=10&precoMax=100
    @GetMapping
    public ResponseEntity<List<ProdutoDTO>> listarTodos(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Double precoMin,
            @RequestParam(required = false) Double precoMax) {
        
        if (nome != null) {
            return ResponseEntity.ok(service.buscarPorNome(nome));
        }
        if (precoMin != null && precoMax != null) {
            return ResponseEntity.ok(service.buscarPorPreco(precoMin, precoMax));
        }
        
        return ResponseEntity.ok(service.listarTodos());
    }

    // Buscar por ID -> GET /produtos/1
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // Atualizar produto -> PUT /produtos/1
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ProdutoDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    // Deletar produto -> DELETE /produtos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
