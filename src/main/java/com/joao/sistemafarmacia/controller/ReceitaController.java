package com.joao.sistemafarmacia.controller;

import com.joao.sistemafarmacia.dao.ReceitaDAO;
import com.joao.sistemafarmacia.model.ItensReceita;
import com.joao.sistemafarmacia.model.Receita;
import com.joao.sistemafarmacia.patterns.ControllerFactory;
import java.util.List;

/**
 *
 * @author Joao
 */
public class ReceitaController implements Controller {

    private final ReceitaDAO receitaDAO;
    private final ItensReceitaController itensReceitaController;

    public ReceitaController() {
        this.receitaDAO = ReceitaDAO.getInstance();
        this.itensReceitaController = (ItensReceitaController) ControllerFactory.criar("itensReceita");
    }

    public Receita salvar(Receita receita) {
        receita = receitaDAO.salvar(receita);
        salvarItens(receita);
        return receita;
    }

    public Receita editar(Receita receita) {
        receita = receitaDAO.editar(receita);
        itensReceitaController.deletarPorReceita(receita.getId());
        salvarItens(receita);
        return receita;
    }

    public void deletar(Long id) {
        itensReceitaController.deletarPorReceita(id);
        receitaDAO.deletar(id);
    }

    public List<Receita> buscarReceitas() {
        return carregarItens(receitaDAO.buscarTodos());
    }

    public List<Receita> buscarReceitas(String nomeMedico) {
        return carregarItens(receitaDAO.buscarPorNomeMedico(nomeMedico));
    }

    public List<Receita> buscarReceitas(Long pedidoId) {
        return carregarItens(receitaDAO.buscarPorPedido(pedidoId));
    }

    public double calcularValor(Receita receita) {
        double valor = 0;
        for (ItensReceita item : receita.getInsumos()) {
            valor += calcularValor(item);
        }
        return valor;
    }

    public double calcularValor(ItensReceita item) {
        return item.getInsumo().getValor() * item.getQuantidade();
    }

    private void salvarItens(Receita receita) {
        for (ItensReceita item : receita.getInsumos()) {
            item.setReceita(receita);
            itensReceitaController.salvar(item);
        }
    }

    private List<Receita> carregarItens(List<Receita> receitas) {
        for (Receita receita : receitas) {
            receita.setInsumos(itensReceitaController.buscarItens(receita.getId()));
        }
        return receitas;
    }
}
