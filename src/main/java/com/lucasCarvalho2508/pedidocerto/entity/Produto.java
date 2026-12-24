package com.lucasCarvalho2508.pedidocerto.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

/*
* produto(
id UUID PRIMARY KEY,
SKU VARCHAR(11) UNIQUE NOT NULL,
nome VARCHAR(100) NOT NULL,
preco NUMERIC(10,2) CHECK (preco > 0) NOT NULL,
ativo BOOLEAN DEFAULT TRUE NOT NULL,
total_estoque INTEGER CHECK (total_estoque >= 0) DEFAULT 0 NOT NULL
);
* */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true, length = 11, nullable = false)
    private String sku;
    @Column(length = 100, nullable = false)
    private String nome;
    @Column(precision = 10, scale = 2, nullable = false)
    @DecimalMin("0.01")
    private BigDecimal preco;
    @Column(nullable = false)
    private Boolean ativo = true;
    @Column(name = "total_estoque", nullable = false)
    @Min(0)
    private Integer totalEstoque = 0;

    public void adicionarEstoque(Integer quantidade) {
        this.totalEstoque += quantidade;
    }
}
