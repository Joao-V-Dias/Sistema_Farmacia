package com.joao.sistemafarmacia.patterns;

/**
 *
 * @author Joao
 */
public interface Subject {
    void adicionarObservador(Observer observer);
    void notificarObservadores();
}
