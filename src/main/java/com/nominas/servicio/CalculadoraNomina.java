package com.nominas.servicio;
import com.nominas.estrategia.CalculoNominaEstandar;
import com.nominas.estrategia.CalculoNominaStrategy;
import com.nominas.modelo.Empleado;
/** Contexto de Strategy: delega el cálculo en la estrategia configurada. */
public class CalculadoraNomina {
    private final CalculoNominaStrategy estrategia;
    public CalculadoraNomina() { this(new CalculoNominaEstandar()); }
    public CalculadoraNomina(CalculoNominaStrategy estrategia) {
        if (estrategia == null) throw new IllegalArgumentException("La estrategia es obligatoria");
        this.estrategia = estrategia;
    }
    public int calcular(Empleado empleado) { return estrategia.calcular(empleado); }
}
