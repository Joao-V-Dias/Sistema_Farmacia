package com.joao.sistemafarmacia.patterns;

public interface AuditoriaStrategy<T> {
    void auditar(T item);
}
