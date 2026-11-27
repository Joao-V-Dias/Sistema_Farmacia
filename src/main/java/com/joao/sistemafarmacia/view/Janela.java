package com.joao.sistemafarmacia.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

/**
 *
 * @author Joao
 */
public class Janela extends javax.swing.JFrame {

    protected void mensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    protected LocalDate lerData(String data, String campo) {
        try {
            return LocalDate.parse(data, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(campo + " inválida. Use o formato dd/mm/aaaa");
        }
    }

    protected String formatarData(LocalDate data) {
        return data != null ? data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";
    }
}
