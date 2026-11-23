package com.joao.sistemafarmacia.patterns;

import com.joao.sistemafarmacia.controller.InsumoController;
import com.joao.sistemafarmacia.model.Compra;
import com.joao.sistemafarmacia.model.Insumo;

public class ConfirmarRecebimento implements AuditoriaStrategy<Compra> {

    @Override
    public void auditar(Compra compra) {
        if (!compra.getStatus().equals("AGUARDANDO RECEBIMENTO")) {
            throw new IllegalArgumentException("Esta compra já foi auditada");
        }
        Insumo insumo = compra.getInsumo();
        insumo.setQuantidade(insumo.getQuantidade() + compra.getQuantidade());
        InsumoController insumoController = (InsumoController) ControllerFactory.criar("insumo");
        insumoController.editar(insumo);

        compra.setStatus("RECEBIDA");
    }
}
