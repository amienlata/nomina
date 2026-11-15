package com.nominas.factory;
import com.nominas.comando.Comando;
/**
 * Factory Method: la clase base define el método de creación; las fábricas
 * concretas deciden qué comando corresponde a cada acción.
 */
public abstract class ComandoFactory {
    public Comando obtenerComando(String accion) {
        return crearComando(accion);
    }
    protected abstract Comando crearComando(String accion);
}
