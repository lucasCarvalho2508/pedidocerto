-- V3: altera o CHECK de status_pedido para o padrao do enum Java
-- (EM_ANDAMENTO, FINALIZADO, CANCELADO), sem editar a V2 aplicada.

ALTER TABLE pedido
    DROP CONSTRAINT pedido_status_pedido_check;

ALTER TABLE pedido
    ADD CONSTRAINT pedido_status_pedido_check
        CHECK (status_pedido IN ('EM_ANDAMENTO', 'FINALIZADO', 'CANCELADO'));
