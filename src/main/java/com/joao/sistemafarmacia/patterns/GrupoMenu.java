package com.joao.sistemafarmacia.patterns;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

/**
 *
 * @author Joao
 */
public class GrupoMenu implements ItemMenu {

    private final String texto;
    private final List<ItemMenu> itens;

    public GrupoMenu(String texto) {
        this.texto = texto;
        this.itens = new ArrayList<>();
    }

    public GrupoMenu adicionar(ItemMenu item) {
        itens.add(item);
        return this;
    }

    public List<ItemMenu> getItens() {
        return itens;
    }

    @Override
    public JMenuItem criar() {
        JMenu menu = new JMenu(texto);
        for (ItemMenu item : itens) {
            menu.add(item.criar());
        }
        return menu;
    }
}
