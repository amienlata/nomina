package com.nominas.comando;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
/** Comando reutilizable para presentar un formulario JSP. */
public class MostrarFormularioComando implements Comando {
    private final String vista;
    public MostrarFormularioComando(String vista) { this.vista = vista; }
    @Override public void ejecutar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(vista).forward(request, response);
    }
}
