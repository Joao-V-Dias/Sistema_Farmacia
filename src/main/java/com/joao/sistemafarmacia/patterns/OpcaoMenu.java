package com.joao.sistemafarmacia.patterns;

import javax.swing.JMenuItem;

/**
 *
 * @author Joao
 */
public class OpcaoMenu implements ItemMenu {

    private final String texto;
    private final Runnable acao;

    public OpcaoMenu(String texto, Runnable acao) {
        this.texto = texto;
        this.acao = acao;
    }

    @Override
    public JMenuItem criar() {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(evt -> acao.run());
        return item;
    }
}
