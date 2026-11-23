package com.joao.sistemafarmacia.patterns;

public interface Subject {
    void adicionarObservador(Observer observer);
    void notificarObservadores();
}
