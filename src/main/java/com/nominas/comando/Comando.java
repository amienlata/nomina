package com.nominas.comando;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
/** Command: representa una operación HTTP de la aplicación. */
public interface Comando {
    void ejecutar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException;
}
