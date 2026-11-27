package com.joao.sistemafarmacia.controller;

import com.joao.sistemafarmacia.model.Compra;
import com.joao.sistemafarmacia.model.Pedido;
import com.joao.sistemafarmacia.model.Receita;
import com.joao.sistemafarmacia.patterns.AuditoriaStrategy;
import com.joao.sistemafarmacia.patterns.ControllerFactory;
import java.util.List;

/**
 *
 * @author Joao
 */
public class AuditoriaController implements Controller {

    private final CompraController compraController;
    private final ManipulacaoController manipulacaoController;

    public AuditoriaController() {
        this.compraController = (CompraController) ControllerFactory.criar("compra");
        this.manipulacaoController = (ManipulacaoController) ControllerFactory.criar("manipulacao");
    }

    public List<Compra> buscarCompras() {
        return compraController.buscarCompras();
    }

    public Compra auditar(Compra compra, AuditoriaStrategy<Compra> strategy) {
        return compraController.auditar(compra, strategy);
    }

    public List<Pedido> buscarPedidosManipulados() {
        return manipulacaoController.buscarPedidosManipulados();
    }

    public List<Receita> buscarReceitas(Long pedidoId) {
        return manipulacaoController.buscarReceitas(pedidoId);
    }

    public Pedido auditar(Pedido pedido, AuditoriaStrategy<Pedido> strategy) {
        return manipulacaoController.auditar(pedido, strategy);
    }
}
