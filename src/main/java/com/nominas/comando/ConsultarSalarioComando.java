package com.nominas.comando;
import com.nominas.modelo.EmpleadoDAO;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
/** Comando para consultar el salario asociado a un DNI. */
public class ConsultarSalarioComando implements Comando {
    @Override public void ejecutar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String dni = request.getParameter("dni");
        if (dni == null || dni.trim().isEmpty()) {
            request.setAttribute("mensajeError", "Introduce el DNI del empleado.");
            request.getRequestDispatcher("/WEB-INF/vistas/formularios/salario-form.jsp").forward(request, response);
            return;
        }
        try {
            String dniLimpio = dni.trim();
            Integer sueldo = new EmpleadoDAO().obtenerSueldo(dniLimpio);
            if (sueldo == null) request.setAttribute("mensajeError",
                    "No existe un salario asociado a ese DNI.");
            else {
                request.setAttribute("dni", dniLimpio);
                request.setAttribute("sueldo", sueldo);
            }
            request.getRequestDispatcher("/WEB-INF/vistas/salario-resultado.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("No se pudo consultar el salario", e);
        }
    }
}
