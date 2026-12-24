package com.lucasCarvalho2508.pedidocerto.exeption;

import lombok.Getter;

@Getter
public class RegraNegocioException extends RuntimeException {

    private final String campo;
    private final String motivo;

    public RegraNegocioException(String campo, String motivo) {
        super(campo+ ": "+ motivo);

        this.campo = campo;
        this.motivo = motivo;
    }
}
