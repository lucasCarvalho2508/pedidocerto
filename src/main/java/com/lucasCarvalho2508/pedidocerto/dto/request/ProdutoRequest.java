package com.lucasCarvalho2508.pedidocerto.dto.request;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProdutoRequest(
        String nome,
        String sku,
        BigDecimal preco,
        Integer totalEstoque
) {
}
