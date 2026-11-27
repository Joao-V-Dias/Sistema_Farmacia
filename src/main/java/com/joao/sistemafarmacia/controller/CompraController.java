package com.joao.sistemafarmacia.controller;

import com.joao.sistemafarmacia.dao.CompraDAO;
import com.joao.sistemafarmacia.model.Compra;
import com.joao.sistemafarmacia.patterns.AuditoriaStrategy;
import com.joao.sistemafarmacia.patterns.ControllerFactory;
import com.joao.sistemafarmacia.patterns.Observer;
import com.joao.sistemafarmacia.patterns.Subject;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Joao
 */
public class CompraController implements Controller, Subject {

    private final CompraDAO compraDAO;
    private final SolicitacaoController solicitacaoController;
    private final List<Observer> observadores;

    public CompraController() {
        this.compraDAO = CompraDAO.getInstance();
        this.solicitacaoController = (SolicitacaoController) ControllerFactory.criar("solicitacao");
        this.observadores = new ArrayList<>();
    }

    public Compra salvar(Compra compra) {
        if (!compra.getSolicitacao().getStatus().equals("PENDENTE")) {
            throw new IllegalArgumentException("Esta solicitação já foi comprada");
        }
        if (compra.getQuantidade() <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }
        compra.setInsumo(compra.getSolicitacao().getInsumo());
        compra.setStatus("AGUARDANDO RECEBIMENTO");
        compra = compraDAO.salvar(compra);

        compra.getSolicitacao().setStatus("COMPRADA");
        solicitacaoController.editar(compra.getSolicitacao());
        notificarObservadores();
        return compra;
    }

    public List<Compra> buscarCompras() {
        return compraDAO.buscarTodos();
    }

    public Compra auditar(Compra compra, AuditoriaStrategy<Compra> strategy) {
        strategy.auditar(compra);
        compra = compraDAO.editar(compra);
        notificarObservadores();
        return compra;
    }

    @Override
    public void adicionarObservador(Observer observer) {
        observadores.add(observer);
    }

    @Override
    public void notificarObservadores() {
        for (Observer observer : observadores) {
            observer.atualizar();
        }
    }
}
