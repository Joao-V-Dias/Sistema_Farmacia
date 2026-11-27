package com.joao.sistemafarmacia.view;

import com.joao.sistemafarmacia.model.Pedido;
import com.joao.sistemafarmacia.controller.PedidoController;
import com.joao.sistemafarmacia.patterns.ControllerFactory;
import com.joao.sistemafarmacia.patterns.Observer;
import java.util.List;
import javax.swing.JTable;

/**
 *
 * @author Joao
 */
public class PedidoListaPanel extends ListaPanel<Pedido> implements Observer {

    private final PedidoController pedidoController;

    public PedidoListaPanel() {
        initComponents();
        this.pedidoController = (PedidoController) ControllerFactory.criar("pedido");
        pedidoController.adicionarObservador(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabPedido = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("BUSCAR PEDIDO");

        txtCpf.addCaretListener(this::txtCpfCaretUpdate);

        tabPedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Cliente", "CPF", "Data Pedido", "Valor", "Status"
            }
        ));
        tabPedido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tabPedidoMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tabPedido);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1029, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtCpfCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtCpfCaretUpdate
        carregarTabela();
    }//GEN-LAST:event_txtCpfCaretUpdate

    private void tabPedidoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabPedidoMousePressed
        if (evt.getClickCount() == 2) {
            int linha = tabPedido.rowAtPoint(evt.getPoint());
            if (linha >= 0) {
                new PedidoReceitasView(buscarItem(linha).getId()).setVisible(true);
            }
        }
    }//GEN-LAST:event_tabPedidoMousePressed

    @Override
    public void atualizar() {
        carregarTabela();
    }

    @Override
    protected JTable getTabela() {
        return tabPedido;
    }

    @Override
    protected List<Pedido> buscarItens() {
        return pedidoController.buscarPedidosPorCpf(txtCpf.getText());
    }

    @Override
    protected Object[] mapearLinha(Pedido pedido) {
        return new Object[]{
            pedido.getId(), pedido.getCliente().getNome(), pedido.getCliente().getCpf(),
            pedido.getDataPedido(), pedido.getValor(), pedido.getStatus()
        };
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabPedido;
    private javax.swing.JTextField txtCpf;
    // End of variables declaration//GEN-END:variables
}
