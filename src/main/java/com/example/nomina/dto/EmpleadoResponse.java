package com.example.nomina.dto;

import com.example.nomina.model.Empleado;

public record EmpleadoResponse(
        String nombre,
        String dni,
        char sexo,
        int categoria,
        int anyos,
        Integer sueldo) {

    public static EmpleadoResponse from(Empleado empleado, Integer sueldo) {
        return new EmpleadoResponse(
                empleado.getNombre(),
                empleado.getDni(),
                empleado.getSexo(),
                empleado.getCategoria(),
                empleado.getAnyos(),
                sueldo);
    }
}
