package com.nominas.factory;
import com.nominas.comando.*;
/** Fábrica concreta de comandos de la aplicación de nóminas. */
public class ComandoNominasFactory extends ComandoFactory {
    @Override protected Comando crearComando(String accion) {
        if (accion == null || accion.isEmpty() || "inicio".equals(accion))
            return new MostrarFormularioComando("/index.jsp");
        switch (accion) {
            case "empleados": return new ListarEmpleadosComando();
            case "buscar": return new BuscarEmpleadosComando();
            case "salario": return new ConsultarSalarioComando();
            case "form-busqueda": return new MostrarFormularioComando("/WEB-INF/vistas/formularios/busqueda-form.jsp");
            case "form-salario": return new MostrarFormularioComando("/WEB-INF/vistas/formularios/salario-form.jsp");
            default: return null;
        }
    }
}
