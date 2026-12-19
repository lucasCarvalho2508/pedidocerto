package com.lucasCarvalho2508.pedidocerto.entity;
/*
* CREATE TABLE pedido (
                        id UUID PRIMARY KEY,
                        cliente_id UUID NOT NULL REFERENCES cliente(id),
                        total_pedido NUMERIC(10,2) NOT NULL,
                        criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        status_pedido VARCHAR(20) NOT NULL
                            CHECK (status_pedido IN ('em andamento', 'finalizado', 'cancelado'))
);*/

import com.lucasCarvalho2508.pedidocerto.enumModel.StatusPedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_pedido", nullable = false)
    private StatusPedido statusPedido;

    @Column(name = "total_pedido",precision = 10, scale = 2,nullable = false)
    private BigDecimal totalPedido;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;
    @PrePersist
    void preencherCriadoEm() {
        if (this.criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

}
