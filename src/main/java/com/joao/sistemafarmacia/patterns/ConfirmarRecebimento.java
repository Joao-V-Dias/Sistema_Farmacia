package com.joao.sistemafarmacia.patterns;

import com.joao.sistemafarmacia.controller.InsumoController;
import com.joao.sistemafarmacia.model.Compra;

/**
 *
 * @author Joao
 */
public class ConfirmarRecebimento implements AuditoriaStrategy<Compra> {

    @Override
    public void auditar(Compra compra) {
        if (!compra.getStatus().equals("AGUARDANDO RECEBIMENTO")) {
            throw new IllegalArgumentException("Esta compra já foi auditada");
        }
        InsumoController insumoController = (InsumoController) ControllerFactory.criar("insumo");
        insumoController.darEntrada(compra.getInsumo().getId(), compra.getQuantidade());

        compra.setStatus("RECEBIDA");
    }
}
