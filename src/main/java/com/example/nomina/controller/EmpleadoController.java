
package com.example.nomina.controller;

import com.example.nomina.model.Empleado;
import com.example.nomina.model.EmpleadoDAO;
import com.example.nomina.model.DatosNoCorrectosException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoDAO empleadoDAO;

    public EmpleadoController(EmpleadoDAO empleadoDAO) {
        this.empleadoDAO = empleadoDAO;
    }

    @GetMapping
    public String listarEmpleados(Model model) throws SQLException {
        List<Empleado> empleados = empleadoDAO.obtenerTodos();
        model.addAttribute("empleados", empleados);
        model.addAttribute("sueldos", obtenerSueldos(empleados));
        return "empleados";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        try {
            model.addAttribute("empleado",
                    new Empleado("", "", 'M', 1, 0));
        } catch (DatosNoCorrectosException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "formulario-empleado";
    }

    @PostMapping("/guardar")
    public String guardarEmpleado(
            @RequestParam String nombre,
            @RequestParam String dni,
            @RequestParam char sexo,
            @RequestParam int categoria,
            @RequestParam int anyos,
            Model model) {
        try {
            Empleado empleado = new Empleado(
                    nombre, dni, sexo, categoria, anyos);
            empleadoDAO.altaEmpleado(empleado);
            return "redirect:/empleados";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "formulario-empleado";
        }
    }

    @GetMapping("/buscar")
    public String buscarEmpleados(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String sexo,
            @RequestParam(required = false) Integer categoria,
            @RequestParam(required = false) Integer anyos,
            Model model) throws SQLException {

        List<Empleado> empleados = empleadoDAO.buscarEmpleados(
                nombre == null ? "" : nombre,
                dni == null ? "" : dni,
                sexo == null ? "" : sexo,
                categoria,
                anyos
        );

        model.addAttribute("empleados", empleados);
        model.addAttribute("sueldos", obtenerSueldos(empleados));
        return "empleados";
    }

    @GetMapping("/editar/{dni}")
    public String mostrarFormularioEdicion(
            @PathVariable String dni, Model model) throws Exception {

        Empleado empleado = empleadoDAO.buscarEmpleado(dni);
        if (empleado == null) {
            return "redirect:/empleados";
        }
        model.addAttribute("empleado", empleado);
        return "editar-empleado";
    }

    @PostMapping("/actualizar")
    public String actualizarEmpleado(
            @RequestParam String nombre,
            @RequestParam String dni,
            @RequestParam char sexo,
            @RequestParam int categoria,
            @RequestParam int anyos,
            Model model) {

        try {
            Empleado empleado = new Empleado(
                    nombre, dni, sexo, categoria, anyos);
            empleadoDAO.actualizarEmpleado(empleado);
            return "redirect:/empleados";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("nombre", nombre);
            model.addAttribute("dni", dni);
            model.addAttribute("sexo", sexo);
            model.addAttribute("categoria", categoria);
            model.addAttribute("anyos", anyos);
            return "editar-empleado";
        }
    }

    @PostMapping("/eliminar/{dni}")
    public String eliminarEmpleado(
            @PathVariable String dni) throws SQLException {
        empleadoDAO.eliminarEmpleado(dni);
        return "redirect:/empleados";
    }

    private Map<String, Integer> obtenerSueldos(
            List<Empleado> empleados) throws SQLException {

        Map<String, Integer> sueldos = new HashMap<>();
        for (Empleado empleado : empleados) {
            sueldos.put(
                    empleado.getDni(),
                    empleadoDAO.obtenerSueldo(empleado.getDni())
            );
        }
        return sueldos;
    }
}
