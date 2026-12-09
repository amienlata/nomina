package com.example.nomina;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "API de gestión de nóminas",
        version = "1.0",
        description = "Operaciones REST sobre empleados y nóminas"))
public class NominaSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(NominaSpringApplication.class, args);
    }
}
