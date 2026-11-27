package com.joao.sistemafarmacia.patterns;

import com.joao.sistemafarmacia.model.Pedido;

/**
 *
 * @author Joao
 */
public class ReprovarManipulacao implements AuditoriaStrategy<Pedido> {

    @Override
    public void auditar(Pedido pedido) {
        if (!pedido.getStatus().equals("MANIPULADO")) {
            throw new IllegalArgumentException("Este pedido já foi auditado");
        }
        pedido.setStatus("REPROVADO");
    }
}
