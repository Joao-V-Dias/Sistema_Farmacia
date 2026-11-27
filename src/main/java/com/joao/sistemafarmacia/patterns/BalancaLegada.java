package com.joao.sistemafarmacia.patterns;

/**
 *
 * @author Joao
 */
public class BalancaLegada {

    public long pesarEmMiligramas(long miligramas) {
        if (miligramas <= 0) {
            throw new IllegalArgumentException("A balança não aceita pesagem zerada ou negativa");
        }
        return miligramas;
    }
}
