package com.nominas.modelo;
import com.nominas.servicio.CalculadoraNomina;
/** Fachada de compatibilidad para el cálculo de nóminas. */
public class Nomina {
    private static final CalculadoraNomina CALCULADORA = new CalculadoraNomina();
    private Nomina() {}
    public static int calcularSueldo(Empleado empleado) {
        return CALCULADORA.calcular(empleado);
    }
}
