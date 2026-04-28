package com.loja.api.repository;

import com.loja.api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface que fornece métodos prontos para o CRUD básico (save, findById, delete, etc).
 * O Spring Data JPA cria a implementação automaticamente em tempo de execução.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Filtro por nome (contendo o termo ignorando maiúsculas/minúsculas)
    List<Produto> findByNomeContainingIgnoreCase(String nome);

    // Filtro por faixa de preço
    List<Produto> findByPrecoBetween(Double min, Double max);
}
