package com.lucasCarvalho2508.pedidocerto.dto.response;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
public record ProdutoResponse(
        UUID id,
        String nome,
        String sku,
        BigDecimal preco,
        boolean ativo,
        Integer totalEstoque
) {
}
