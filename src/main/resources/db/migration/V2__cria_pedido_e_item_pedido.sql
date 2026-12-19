-- V2: cria pedido e item_pedido (Sprint 0)

CREATE TABLE pedido (
                        id UUID PRIMARY KEY,
                        cliente_id UUID NOT NULL REFERENCES cliente(id),
                        total_pedido NUMERIC(10,2) NOT NULL,
                        criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        status_pedido VARCHAR(20) NOT NULL
                            CHECK (status_pedido IN ('em andamento', 'finalizado', 'cancelado'))
);

CREATE TABLE item_pedido (
                             id UUID PRIMARY KEY,
                             pedido_id UUID NOT NULL REFERENCES pedido(id),
                             produto_id UUID NOT NULL REFERENCES produto(id),
                             quantidade INTEGER NOT NULL CHECK (quantidade > 0),
                             preco_unitario NUMERIC(10,2) NOT NULL
);

CREATE INDEX idx_pedido_cliente_id
    ON pedido (cliente_id);

CREATE INDEX idx_item_pedido_pedido_id
    ON item_pedido (pedido_id);

CREATE INDEX idx_item_pedido_produto_id
    ON item_pedido (produto_id);
