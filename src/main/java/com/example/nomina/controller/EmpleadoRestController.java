package com.example.nomina.controller;

import com.example.nomina.dto.EmpleadoRequest;
import com.example.nomina.dto.EmpleadoResponse;
import com.example.nomina.model.DatosNoCorrectosException;
import com.example.nomina.model.Empleado;
import com.example.nomina.model.EmpleadoDAO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.net.URI;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/empleados")
@Tag(name = "Empleados", description = "Gestión REST de empleados y nóminas")
public class EmpleadoRestController {

    private final EmpleadoDAO empleadoDAO;

    public EmpleadoRestController(EmpleadoDAO empleadoDAO) {
        this.empleadoDAO = empleadoDAO;
    }

    @GetMapping
    @Operation(summary = "Listar empleados con su sueldo")
    public List<EmpleadoResponse> listar() throws SQLException {
        List<EmpleadoResponse> respuesta = new ArrayList<>();
        for (Empleado empleado : empleadoDAO.obtenerTodos()) {
            respuesta.add(respuestaDe(empleado));
        }
        return respuesta;
    }

    @GetMapping("/{dni}")
    @Operation(summary = "Consultar un empleado por DNI")
    public EmpleadoResponse buscar(@PathVariable String dni) throws SQLException {
        return respuestaDe(obtenerEmpleado(dni));
    }

    @PostMapping
    @Operation(summary = "Dar de alta un empleado")
    public ResponseEntity<EmpleadoResponse> crear(
            @RequestBody EmpleadoRequest request) throws SQLException {
        Empleado empleado = convertir(request);
        empleadoDAO.altaEmpleado(empleado);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{dni}")
                .buildAndExpand(empleado.getDni())
                .toUri();
        return ResponseEntity.created(location).body(respuestaDe(empleado));
    }

    @PutMapping("/{dni}")
    @Operation(summary = "Actualizar un empleado")
    public EmpleadoResponse actualizar(
            @PathVariable String dni,
            @RequestBody EmpleadoRequest request) throws SQLException {
        obtenerEmpleado(dni);
        Empleado empleado = convertir(request);
        if (!dni.equals(empleado.getDni())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El DNI del cuerpo debe coincidir con la URL");
        }
        empleadoDAO.actualizarEmpleado(empleado);
        return respuestaDe(empleado);
    }

    @DeleteMapping("/{dni}")
    @Operation(summary = "Eliminar un empleado y su nómina")
    public ResponseEntity<Void> eliminar(@PathVariable String dni)
            throws SQLException {
        obtenerEmpleado(dni);
        empleadoDAO.eliminarEmpleado(dni);
        return ResponseEntity.noContent().build();
    }

    private Empleado obtenerEmpleado(String dni) throws SQLException {
        Empleado empleado = empleadoDAO.buscarEmpleado(dni);
        if (empleado == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No existe un empleado con ese DNI");
        }
        return empleado;
    }

    private EmpleadoResponse respuestaDe(Empleado empleado) throws SQLException {
        return EmpleadoResponse.from(
                empleado, empleadoDAO.obtenerSueldo(empleado.getDni()));
    }

    private Empleado convertir(EmpleadoRequest request) {
        if (request == null
                || request.nombre() == null
                || request.nombre().isBlank()
                || request.dni() == null
                || request.sexo() == null
                || request.categoria() == null
                || request.anyos() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Todos los campos del empleado son obligatorios");
        }

        try {
            return new Empleado(
                    request.nombre(),
                    request.dni(),
                    request.sexo(),
                    request.categoria(),
                    request.anyos());
        } catch (DatosNoCorrectosException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
    }
}
