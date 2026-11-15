package com.nominas.estrategia;
import com.nominas.modelo.Empleado;
/** Estrategia que conserva la fórmula de nómina de la aplicación original. */
public class CalculoNominaEstandar implements CalculoNominaStrategy {
    private static final int[] SUELDO_BASE = {
        50000, 70000, 90000, 110000, 130000,
        150000, 170000, 190000, 210000, 230000
    };
    @Override public int calcular(Empleado empleado) {
        return SUELDO_BASE[empleado.getCategoria() - 1] + 5000 * empleado.getAnyos();
    }
}
