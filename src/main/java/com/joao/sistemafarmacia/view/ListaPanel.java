package com.joao.sistemafarmacia.view;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Joao
 */
public abstract class ListaPanel<T> extends javax.swing.JPanel {

    protected List<T> itens;

    public ListaPanel() {
        this.itens = new ArrayList<>();
    }

    public void carregarTabela() {
        try {
            itens = buscarItens();
            DefaultTableModel tabela = (DefaultTableModel) getTabela().getModel();
            tabela.setNumRows(0);
            itens.forEach(item -> tabela.addRow(mapearLinha(item)));
            aposCarregar();
        } catch (RuntimeException ex) {
            mensagem(ex.getMessage());
        }
    }

    protected void aposCarregar() {
    }

    protected T buscarItem(int linha) {
        return itens.get(getTabela().convertRowIndexToModel(linha));
    }

    protected T buscarSelecionado(String aviso) {
        int linha = getTabela().getSelectedRow();
        if (linha < 0) {
            mensagem(aviso);
            return null;
        }
        return buscarItem(linha);
    }

    protected void mensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    protected abstract JTable getTabela();

    protected abstract List<T> buscarItens();

    protected abstract Object[] mapearLinha(T item);
}
