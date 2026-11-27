package com.joao.sistemafarmacia.patterns;

/**
 *
 * @author Joao
 */
public interface AuditoriaStrategy<T> {
    void auditar(T item);
}
