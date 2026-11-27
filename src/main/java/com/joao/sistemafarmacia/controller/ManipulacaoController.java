package com.joao.sistemafarmacia.controller;

import com.joao.sistemafarmacia.model.ItensReceita;
import com.joao.sistemafarmacia.model.Pedido;
import com.joao.sistemafarmacia.model.Receita;
import com.joao.sistemafarmacia.patterns.AuditoriaStrategy;
import com.joao.sistemafarmacia.patterns.Balanca;
import com.joao.sistemafarmacia.patterns.BalancaAdapter;
import com.joao.sistemafarmacia.patterns.BalancaLegada;
import com.joao.sistemafarmacia.patterns.ControllerFactory;
import java.util.List;

/**
 *
 * @author Joao
 */
public class ManipulacaoController implements Controller {

    private final PedidoController pedidoController;
    private final ReceitaController receitaController;
    private final InsumoController insumoController;
    private final Balanca balanca;

    public ManipulacaoController() {
        this.pedidoController = (PedidoController) ControllerFactory.criar("pedido");
        this.receitaController = (ReceitaController) ControllerFactory.criar("receita");
        this.insumoController = (InsumoController) ControllerFactory.criar("insumo");
        this.balanca = new BalancaAdapter(new BalancaLegada());
    }

    public List<Pedido> buscarPedidos() {
        return pedidoController.buscarPedidos();
    }

    public List<Pedido> buscarPedidosManipulados() {
        return pedidoController.buscarPedidos("MANIPULADO");
    }

    public List<Receita> buscarReceitas(Long pedidoId) {
        return receitaController.buscarReceitas(pedidoId);
    }

    public Pedido manipular(Pedido pedido) {
        if (!pedido.getStatus().equals("PENDENTE")) {
            throw new IllegalArgumentException("Este pedido já foi manipulado");
        }
        List<Receita> receitas = receitaController.buscarReceitas(pedido.getId());
        validarEstoque(receitas);

        for (Receita receita : receitas) {
            for (ItensReceita item : receita.getInsumos()) {
                double quantidadePesada = balanca.pesar(item.getQuantidade());
                insumoController.darBaixa(item.getInsumo().getId(), quantidadePesada);
            }
        }
        pedido.setStatus("MANIPULADO");
        return pedidoController.editar(pedido);
    }

    public Pedido auditar(Pedido pedido, AuditoriaStrategy<Pedido> strategy) {
        strategy.auditar(pedido);
        return pedidoController.editar(pedido);
    }

    private void validarEstoque(List<Receita> receitas) {
        for (Receita receita : receitas) {
            for (ItensReceita item : receita.getInsumos()) {
                if (calcularQuantidadeInsumo(receitas, item.getInsumo().getId()) > item.getInsumo().getQuantidade()) {
                    throw new IllegalArgumentException("Estoque insuficiente de " + item.getInsumo().getNome());
                }
            }
        }
    }

    private double calcularQuantidadeInsumo(List<Receita> receitas, Long insumoId) {
        double quantidade = 0;
        for (Receita receita : receitas) {
            for (ItensReceita item : receita.getInsumos()) {
                if (item.getInsumo().getId().equals(insumoId)) {
                    quantidade += item.getQuantidade();
                }
            }
        }
        return quantidade;
    }
}
