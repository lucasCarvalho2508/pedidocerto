package com.lucasCarvalho2508.pedidocerto.entity;
/*
* item_pedido (
                             id UUID PRIMARY KEY,
                             pedido_id UUID NOT NULL REFERENCES pedido(id),
                             produto_id UUID NOT NULL REFERENCES produto(id),
                             quantidade INTEGER NOT NULL CHECK (quantidade > 0),
                             preco_unitario NUMERIC(10,2) NOT NULL
);
*/

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "item_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(nullable = false)
    @Min(1)
    private Integer quantidade;

    @Column(name = "preco_unitario",precision = 10, scale = 2,nullable = false)
    @DecimalMin("0.01")
    private BigDecimal precoUnitario;
}
