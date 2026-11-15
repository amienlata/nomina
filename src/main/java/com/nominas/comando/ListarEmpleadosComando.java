package com.nominas.comando;
import com.nominas.modelo.EmpleadoDAO;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
/** Comando para mostrar todos los empleados. */
public class ListarEmpleadosComando implements Comando {
    @Override public void ejecutar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("empleados", new EmpleadoDAO().obtenerTodos());
            request.getRequestDispatcher("/WEB-INF/vistas/empleados.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("No se pudo consultar el listado de empleados", e);
        }
    }
}
