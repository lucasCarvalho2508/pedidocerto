package com.lucasCarvalho2508.pedidocerto.service;

import com.lucasCarvalho2508.pedidocerto.dto.request.ProdutoRequest;
import com.lucasCarvalho2508.pedidocerto.dto.response.ProdutoResponse;
import com.lucasCarvalho2508.pedidocerto.entity.Produto;
import com.lucasCarvalho2508.pedidocerto.exeption.RegraNegocioException;
import com.lucasCarvalho2508.pedidocerto.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private Produto criar(ProdutoRequest prod) {
        Produto produto = Produto.builder()
                .nome(prod.nome())
                .sku(prod.sku())
                .preco(prod.preco())
                .totalEstoque(prod.totalEstoque())
                .ativo(true)
                .build();

        return produto;
    }

    private Produto atualizar(ProdutoRequest prod, Produto produto) {

        produto.setNome(prod.nome());
        produto.setPreco(prod.preco());
        produto.adicionarEstoque(prod.totalEstoque());
        produto.setAtivo(true);

        return produto;
    }

    public ProdutoResponse cadastrar(ProdutoRequest pReq) {

        if (pReq.sku() == null || pReq.sku().isBlank()) {
            throw new RegraNegocioException("sku", "Não deve estar vazio ou nulo");
        }
        if (pReq.nome() == null || pReq.nome().isBlank()) {
            throw new RegraNegocioException("nome", "Não deve estar vazio ou nulo");
        }
        if (pReq.preco() == null || pReq.preco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraNegocioException("preco", "Não deve ser menor ou igual a zero");
        }
        if (pReq.totalEstoque() == null || pReq.totalEstoque() < 0) {
            throw new RegraNegocioException("totalEstoque", "Não deve ser negativo");
        }

        Optional<Produto> p = produtoRepository
                .findByNomeIgnoreCase(pReq.nome());

        Produto produto = p.isPresent()
                ? atualizar(pReq, p.get())
                : criar(pReq);

        Produto salvo = produtoRepository.save(produto);

        return ProdutoResponse.builder()
                .id(salvo.getId())
                .nome(salvo.getNome())
                .sku(salvo.getSku())
                .preco(salvo.getPreco())
                .ativo(salvo.getAtivo())
                .totalEstoque(salvo.getTotalEstoque())
                .build();
    }


}
