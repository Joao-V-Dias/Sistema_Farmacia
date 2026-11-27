package com.joao.sistemafarmacia.view;

import com.joao.sistemafarmacia.patterns.GrupoMenu;
import com.joao.sistemafarmacia.patterns.ItemMenu;
import com.joao.sistemafarmacia.patterns.OpcaoMenu;
import java.awt.CardLayout;
import javax.swing.JMenuBar;

/**
 *
 * @author Joao
 */
public class Index extends javax.swing.JFrame {

    public Index() {
        initComponents();
        montarMenu();
        setExtendedState(Index.MAXIMIZED_BOTH);
        abrirLista("listarPedido", pedidoListaPanel1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        usuarioListaPanel1 = new com.joao.sistemafarmacia.view.UsuarioListaPanel();
        clienteListaPanel1 = new com.joao.sistemafarmacia.view.ClienteListaPanel();
        insumoListaPanel1 = new com.joao.sistemafarmacia.view.InsumoListaPanel();
        pedidoListaPanel1 = new com.joao.sistemafarmacia.view.PedidoListaPanel();
        estoqueMinimoPanel1 = new com.joao.sistemafarmacia.view.EstoqueMinimoPanel();
        financeiroPanel1 = new com.joao.sistemafarmacia.view.FinanceiroPanel();
        auditoriaRecebimentoPanel1 = new com.joao.sistemafarmacia.view.AuditoriaRecebimentoPanel();
        manipulacaoPanel1 = new com.joao.sistemafarmacia.view.ManipulacaoPanel();
        auditoriaManipulacaoPanel1 = new com.joao.sistemafarmacia.view.AuditoriaManipulacaoPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema Farmacia");

        jPanel1.setLayout(new java.awt.CardLayout());
        jPanel1.add(usuarioListaPanel1, "listarUsuario");
        jPanel1.add(clienteListaPanel1, "listarCliente");
        jPanel1.add(insumoListaPanel1, "listarInsumo");
        jPanel1.add(pedidoListaPanel1, "listarPedido");
        jPanel1.add(estoqueMinimoPanel1, "estoqueMinimo");
        jPanel1.add(financeiroPanel1, "financeiro");
        jPanel1.add(auditoriaRecebimentoPanel1, "auditoriaRecebimento");
        jPanel1.add(manipulacaoPanel1, "manipulacao");
        jPanel1.add(auditoriaManipulacaoPanel1, "auditoriaManipulacao");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void montarMenu() {
        GrupoMenu pedidos = new GrupoMenu("Pedidos")
                .adicionar(new OpcaoMenu("Cadastrar", () -> new PedidoView().setVisible(true)))
                .adicionar(new OpcaoMenu("Consultar", () -> abrirLista("listarPedido", pedidoListaPanel1)));

        GrupoMenu clientes = new GrupoMenu("Clientes")
                .adicionar(new OpcaoMenu("Buscar", () -> abrirLista("listarCliente", clienteListaPanel1)))
                .adicionar(new OpcaoMenu("Adicionar", () -> new ClienteView().setVisible(true)));

        GrupoMenu usuarios = new GrupoMenu("Usuarios")
                .adicionar(new OpcaoMenu("Buscar", () -> abrirLista("listarUsuario", usuarioListaPanel1)))
                .adicionar(new OpcaoMenu("Criar", () -> new UsuarioView().setVisible(true)));

        GrupoMenu insumos = new GrupoMenu("Insumos")
                .adicionar(new OpcaoMenu("Buscar", () -> abrirLista("listarInsumo", insumoListaPanel1)))
                .adicionar(new OpcaoMenu("Cadastrar", () -> new InsumoView().setVisible(true)))
                .adicionar(new OpcaoMenu("Estoque Mínimo", () -> abrirLista("estoqueMinimo", estoqueMinimoPanel1)));

        GrupoMenu financeiro = new GrupoMenu("Financeiro")
                .adicionar(new OpcaoMenu("Visualizar", () -> abrirLista("financeiro", financeiroPanel1)));

        GrupoMenu manipulacao = new GrupoMenu("Manipulacao")
                .adicionar(new OpcaoMenu("Manipular", () -> abrirLista("manipulacao", manipulacaoPanel1)));

        GrupoMenu auditoria = new GrupoMenu("Auditoria")
                .adicionar(new OpcaoMenu("Recebimento", () -> abrirLista("auditoriaRecebimento", auditoriaRecebimentoPanel1)))
                .adicionar(new OpcaoMenu("Manipulação", () -> abrirLista("auditoriaManipulacao", auditoriaManipulacaoPanel1)));

        GrupoMenu principal = new GrupoMenu("Menu")
                .adicionar(pedidos)
                .adicionar(clientes)
                .adicionar(usuarios)
                .adicionar(insumos)
                .adicionar(financeiro)
                .adicionar(manipulacao)
                .adicionar(auditoria);

        JMenuBar barra = new JMenuBar();
        for (ItemMenu item : principal.getItens()) {
            barra.add(item.criar());
        }
        setJMenuBar(barra);
    }

    private void abrirLista(String tela, ListaPanel<?> painel) {
        mostrarTela(tela);
        painel.carregarTabela();
    }

    private void mostrarTela(String tela) {
        CardLayout cl = (CardLayout) jPanel1.getLayout();
        cl.show(jPanel1, tela);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.joao.sistemafarmacia.view.AuditoriaManipulacaoPanel auditoriaManipulacaoPanel1;
    private com.joao.sistemafarmacia.view.AuditoriaRecebimentoPanel auditoriaRecebimentoPanel1;
    private com.joao.sistemafarmacia.view.ClienteListaPanel clienteListaPanel1;
    private com.joao.sistemafarmacia.view.EstoqueMinimoPanel estoqueMinimoPanel1;
    private com.joao.sistemafarmacia.view.FinanceiroPanel financeiroPanel1;
    private com.joao.sistemafarmacia.view.InsumoListaPanel insumoListaPanel1;
    private javax.swing.JPanel jPanel1;
    private com.joao.sistemafarmacia.view.ManipulacaoPanel manipulacaoPanel1;
    private com.joao.sistemafarmacia.view.PedidoListaPanel pedidoListaPanel1;
    private com.joao.sistemafarmacia.view.UsuarioListaPanel usuarioListaPanel1;
    // End of variables declaration//GEN-END:variables
}
