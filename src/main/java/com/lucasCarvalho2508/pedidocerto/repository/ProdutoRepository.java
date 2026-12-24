package com.lucasCarvalho2508.pedidocerto.repository;

import com.lucasCarvalho2508.pedidocerto.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<Produto, UUID> {

    Optional<Produto> findByNomeIgnoreCase(String nome);

    Optional<Produto> findBySku(String sku);
}
