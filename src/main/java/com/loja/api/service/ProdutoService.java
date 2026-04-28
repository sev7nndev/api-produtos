package com.loja.api.service;

import com.loja.api.dto.ProdutoDTO;
import com.loja.api.exception.RecursoNaoEncontradoException;
import com.loja.api.model.Produto;
import com.loja.api.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Camada de serviço: aqui fica a "inteligência" do sistema.
 * O controller chama o serviço, e o serviço chama o repositório.
 */
@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    // Método para listar todos
    public List<ProdutoDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Método para buscar por ID com tratamento de erro
    public ProdutoDTO buscarPorId(Long id) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Não achei o produto com o ID: " + id));
        return converterParaDTO(produto);
    }

    // Salvar um produto novo
    public ProdutoDTO salvar(ProdutoDTO dto) {
        Produto produto = converterParaEntidade(dto);
        Produto salvo = repository.save(produto);
        return converterParaDTO(salvo);
    }

    // Atualizar um produto que já existe
    public ProdutoDTO atualizar(Long id, ProdutoDTO dto) {
        Produto produtoExistente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("ID " + id + " não existe, não dá para atualizar."));
        
        // Atualiza os campos do produto que veio do banco com os dados do DTO
        produtoExistente.setNome(dto.getNome());
        produtoExistente.setDescricao(dto.getDescricao());
        produtoExistente.setPreco(dto.getPreco());
        produtoExistente.setQuantidade(dto.getQuantidade());

        Produto atualizado = repository.save(produtoExistente);
        return converterParaDTO(atualizado);
    }

    // Deletar do banco
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Não encontrei esse produto de ID " + id + " para deletar.");
        }
        repository.deleteById(id);
    }

    // Filtro por nome
    public List<ProdutoDTO> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Filtro por preço
    public List<ProdutoDTO> buscarPorPreco(Double min, Double max) {
        return repository.findByPrecoBetween(min, max).stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Função para transformar Entidade em DTO
    private ProdutoDTO converterParaDTO(Produto produto) {
        return new ProdutoDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getQuantidade()
        );
    }

    // Função para transformar DTO em Entidade
    private Produto converterParaEntidade(ProdutoDTO dto) {
        return new Produto(
                dto.getId(),
                dto.getNome(),
                dto.getDescricao(),
                dto.getPreco(),
                dto.getQuantidade()
        );
    }
}
