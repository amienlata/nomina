package com.example.nomina.controller;

import com.example.nomina.model.Empleado;
import com.example.nomina.model.EmpleadoDAO;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EmpleadoRestControllerTest {

    private EmpleadoDAO empleadoDAO;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        empleadoDAO = mock(EmpleadoDAO.class);
        mockMvc = MockMvcBuilders.standaloneSetup(
                new EmpleadoRestController(empleadoDAO)).build();
    }

    @Test
    void listarDevuelveEmpleadosYSueldosEnJson() throws Exception {
        Empleado empleado = new Empleado(
                "Ana Pérez", "12345678A", 'F', 2, 3);
        when(empleadoDAO.obtenerTodos())
                .thenReturn(new ArrayList<>(List.of(empleado)));
        when(empleadoDAO.obtenerSueldo("12345678A")).thenReturn(2500);

        mockMvc.perform(get("/api/empleados"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"nombre\":\"Ana Pérez\"")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"sueldo\":2500")));
    }

    @Test
    void crearDevuelve201UbicacionYEmpleadoJson() throws Exception {
        when(empleadoDAO.obtenerSueldo("12345678A")).thenReturn(2500);

        mockMvc.perform(post("/api/empleados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nombre": "Ana Pérez",
                                  "dni": "12345678A",
                                  "sexo": "F",
                                  "categoria": 2,
                                  "anyos": 3
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location",
                        org.hamcrest.Matchers.endsWith("/api/empleados/12345678A")))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"categoria\":2")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"sueldo\":2500")));

        verify(empleadoDAO).altaEmpleado(org.mockito.ArgumentMatchers.argThat(
                e -> "12345678A".equals(e.getDni()) && e.getCategoria() == 2));
    }
}
