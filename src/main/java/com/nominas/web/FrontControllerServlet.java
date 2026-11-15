package com.nominas.web;

import com.nominas.comando.Comando;
import com.nominas.factory.ComandoFactory;
import com.nominas.factory.ComandoNominasFactory;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Front Controller: único servlet de entrada para las operaciones de la web.
 * Resuelve la acción solicitada y delega su ejecución en un objeto Command.
 */
@WebServlet(name = "FrontControllerServlet", urlPatterns = {"/controlador/*"})
public class FrontControllerServlet extends HttpServlet {
    private ComandoFactory fabrica;

    @Override public void init() {
        fabrica = new ComandoNominasFactory();
    }

    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        procesar(request, response);
    }

    private void procesar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getPathInfo();
        String accion = (path == null || "/".equals(path)) ? "inicio" : path.substring(1);
        Comando comando = fabrica.obtenerComando(accion);
        if (comando == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Acción no encontrada");
            return;
        }
        try {
            comando.ejecutar(request, response);
        } catch (ServletException e) {
            getServletContext().log("Error al ejecutar la acción: " + accion, e);
            request.setAttribute("mensajeError",
                    "Se ha producido un error al procesar la operación. Comprueba la conexión con la base de datos.");
            request.getRequestDispatcher("/WEB-INF/vistas/error.jsp").forward(request, response);
        }
    }
}
