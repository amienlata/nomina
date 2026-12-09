package com.example.nomina.dto;

public record EmpleadoRequest(
        String nombre,
        String dni,
        Character sexo,
        Integer categoria,
        Integer anyos) {
}
