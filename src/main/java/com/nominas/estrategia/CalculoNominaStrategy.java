package com.nominas.estrategia;
import com.nominas.modelo.Empleado;
/** Strategy: contrato intercambiable para calcular el salario de un empleado. */
public interface CalculoNominaStrategy {
    int calcular(Empleado empleado);
}
