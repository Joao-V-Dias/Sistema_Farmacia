package com.joao.sistemafarmacia.patterns;

/**
 *
 * @author Joao
 */
public class BalancaAdapter implements Balanca {

    private final BalancaLegada balancaLegada;

    public BalancaAdapter(BalancaLegada balancaLegada) {
        this.balancaLegada = balancaLegada;
    }

    @Override
    public double pesar(double gramas) {
        long miligramas = Math.round(gramas * 1000);
        long pesoMedido = balancaLegada.pesarEmMiligramas(miligramas);
        return pesoMedido / 1000.0;
    }
}
