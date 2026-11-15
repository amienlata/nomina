package com.nominas.comando;
import com.nominas.modelo.EmpleadoDAO;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
/** Comando para buscar empleados con filtros opcionales. */
public class BuscarEmpleadosComando implements Comando {
    @Override public void ejecutar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String categoriaTxt = limpio(request.getParameter("categoria"));
            String anyosTxt = limpio(request.getParameter("anyos"));
            Integer categoria = categoriaTxt == null ? null : Integer.valueOf(categoriaTxt);
            Integer anyos = anyosTxt == null ? null : Integer.valueOf(anyosTxt);
            if (categoria != null && (categoria < 1 || categoria > 10))
                throw new IllegalArgumentException("La categoría debe estar entre 1 y 10.");
            if (anyos != null && anyos < 0)
                throw new IllegalArgumentException("Los años trabajados no pueden ser negativos.");
            String sexo = limpio(request.getParameter("sexo"));
            if (sexo != null && !sexo.equals("M") && !sexo.equals("F"))
                throw new IllegalArgumentException("Selecciona un sexo válido.");
            request.setAttribute("empleados", new EmpleadoDAO().buscarEmpleados(
                request.getParameter("nombre"), request.getParameter("dni"), sexo, categoria, anyos));
            request.getRequestDispatcher("/WEB-INF/vistas/busqueda-resultados.jsp").forward(request, response);
        } catch (IllegalArgumentException e) {
            request.setAttribute("mensajeError", e.getMessage() == null
                ? "Los filtros numéricos no son válidos." : e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vistas/formularios/busqueda-form.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("No se pudo buscar empleados", e);
        }
    }
    private String limpio(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : valor.trim();
    }
}
