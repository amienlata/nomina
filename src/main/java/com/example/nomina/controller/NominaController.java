
package com.example.nomina.controller;

import com.example.nomina.model.Empleado;
import com.example.nomina.model.EmpleadoDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@Controller
@RequestMapping("/nominas")
public class NominaController {

    private final EmpleadoDAO empleadoDAO;

    public NominaController(EmpleadoDAO empleadoDAO) {
        this.empleadoDAO = empleadoDAO;
    }

    @GetMapping
    public String mostrarConsulta() {
        return "nominas";
    }

    @GetMapping("/consultar")
    public String consultarNomina(@RequestParam String dni, Model model) {
        try {
            Empleado empleado = empleadoDAO.buscarEmpleado(dni);

            if (empleado == null) {
                model.addAttribute("error", "No existe ningún empleado con ese DNI.");
                return "nominas";
            }

            Integer sueldo = empleadoDAO.obtenerSueldo(dni);

            model.addAttribute("empleado", empleado);
            model.addAttribute("sueldo", sueldo);

        } catch (SQLException e) {
            model.addAttribute("error", "No se ha podido consultar la nómina.");
        }

        return "nominas";
    }

    @PostMapping("/recalcular")
    public String recalcularNomina(@RequestParam String dni) {
        try {
            empleadoDAO.recalcularSueldo(dni);
        } catch (Exception e) {
            return "redirect:/nominas?error=recalculo";
        }

        return "redirect:/nominas/consultar?dni=" + dni;
    }
}
