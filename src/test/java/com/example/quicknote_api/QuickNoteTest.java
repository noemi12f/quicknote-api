package com.example.quicknote_api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class QuickNoteTest {

    @Autowired
    private MockMvc mockMvc;

    // Crear una tarea correctamente
    @Test
    void crearTarea() throws Exception {

        String tarea = """
                {
                    "title": "Estudiar Java",
                    "description": "Practicar Spring Boot",
                    "isCompleted": true
                }
                """;

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(tarea))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.title").value("Estudiar Java"))
                .andExpect(jsonPath("$.isCompleted").value(true));
    }

    // Crear una tarea con titulo vacio
    @Test
    void tituloVacio() throws Exception {

        String tarea = """
                {
                    "title": "",
                    "description": "Prueba de validacion",
                    "isCompleted": false
                }
                """;

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(tarea))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                .value("El título es obligatorio"));
    }

    // Buscar una tarea inexistente
    @Test
    void tareaNoEncontrada() throws Exception {

        mockMvc.perform(get("/api/tasks/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                .value("No se encontró la tarea con ID 999"));
    }

    // Validar titulo con espacios
    @Test
    void tituloConEspacios() throws Exception {

        String tarea = """
                {
                    "title": "     "
                }
                """;

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(tarea))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                .value("El título es obligatorio"));
    }
}