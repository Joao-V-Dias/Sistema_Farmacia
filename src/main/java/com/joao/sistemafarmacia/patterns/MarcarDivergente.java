package com.joao.sistemafarmacia.patterns;

import com.joao.sistemafarmacia.model.Compra;

/**
 *
 * @author Joao
 */
public class MarcarDivergente implements AuditoriaStrategy<Compra> {

    @Override
    public void auditar(Compra compra) {
        if (!compra.getStatus().equals("AGUARDANDO RECEBIMENTO")) {
            throw new IllegalArgumentException("Esta compra já foi auditada");
        }
        compra.setStatus("DIVERGENTE");
    }
}
