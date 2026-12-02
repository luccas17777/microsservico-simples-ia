package com.example.microsservicosimplesia;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PessoaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveExecutarCrudDePessoa() throws Exception {
        String body = """
                {"nome":"Ana Silva","email":"ana@example.com","cidade":"São Paulo"}
                """;

        MvcResult creationResult = mockMvc.perform(post("/api/v1/pessoas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("Ana Silva"))
                .andReturn();
        String id = objectMapper.readTree(creationResult.getResponse().getContentAsString())
                .get("id").asText();

        mockMvc.perform(get("/api/v1/pessoas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("ana@example.com"));

        mockMvc.perform(put("/api/v1/pessoas/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Ana Souza","email":"ana.souza@example.com","cidade":"Santos"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana Souza"));

        mockMvc.perform(get("/api/v1/pessoas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cidade").value("Santos"));

        mockMvc.perform(delete("/api/v1/pessoas/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/pessoas/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Pessoa com id " + id + " não encontrada."));
    }

    @Test
    void deveRetornarErrosDeValidacao() throws Exception {
        mockMvc.perform(post("/api/v1/pessoas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":" ","email":"email-invalido","cidade":""}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.nome").exists())
                .andExpect(jsonPath("$.validationErrors.email").value("Informe um email válido."))
                .andExpect(jsonPath("$.path").value("/api/v1/pessoas"));
    }
}
