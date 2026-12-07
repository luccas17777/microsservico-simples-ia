package com.example.microsservicosimplesia;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.microsservicosimplesia.repository.PessoaRepository;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PessoaControllerIntegrationTest {

    private static final byte[] TEST_JWT_KEY = new byte[32];
    private static final String TEST_JWT_KEY_BASE64;

    static {
        new SecureRandom().nextBytes(TEST_JWT_KEY);
        TEST_JWT_KEY_BASE64 = Base64.getEncoder().encodeToString(TEST_JWT_KEY);
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PessoaRepository pessoaRepository;

    @DynamicPropertySource
    static void configureJwtSecret(DynamicPropertyRegistry registry) {
        registry.add("app.security.jwt-secret", () -> TEST_JWT_KEY_BASE64);
    }

    @Test
    void deveRejeitarRequisicaoSemToken() throws Exception {
        mockMvc.perform(get("/api/v1/pessoas"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveRejeitarTokenInvalido() throws Exception {
        mockMvc.perform(get("/api/v1/pessoas")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer token-invalido"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveExecutarCrudDePessoa() throws Exception {
        String authorization = bearerToken();
        String body = """
                {"nome":"Ana Silva","email":"ana@example.com","telefone":"11987654321"}
                """;

        mockMvc.perform(post("/api/v1/pessoas")
                        .header(HttpHeaders.AUTHORIZATION, authorization)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Ana Silva"));
        Long id = pessoaRepository.findByEmail("ana@example.com").getId();

        mockMvc.perform(get("/api/v1/pessoas")
                        .header(HttpHeaders.AUTHORIZATION, authorization))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("ana@example.com"));

        mockMvc.perform(put("/api/v1/pessoas/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, authorization)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Ana Souza","email":"ana.souza@example.com","telefone":"13987654321"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana Souza"));

        mockMvc.perform(get("/api/v1/pessoas/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, authorization))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.telefone").value("13987654321"));

        mockMvc.perform(delete("/api/v1/pessoas/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, authorization))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/pessoas/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, authorization))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Pessoa com id " + id + " não encontrada."));
    }

    @Test
    void deveRetornarErrosDeValidacao() throws Exception {
        String authorization = bearerToken();
        mockMvc.perform(post("/api/v1/pessoas")
                        .header(HttpHeaders.AUTHORIZATION, authorization)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":" ","email":"email-invalido","cidade":""}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.nome").exists())
                .andExpect(jsonPath("$.validationErrors.email").value("Informe um email válido."))
                .andExpect(jsonPath("$.validationErrors.telefone").exists())
                .andExpect(jsonPath("$.path").value("/api/v1/pessoas"));
    }

    private String bearerToken() throws JOSEException {
        Date issuedAt = new Date();
        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject("integration-test")
                .issueTime(issuedAt)
                .expirationTime(Date.from(Instant.now().plusSeconds(300)))
                .build();

        SignedJWT jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);
        jwt.sign(new MACSigner(TEST_JWT_KEY));
        return "Bearer " + jwt.serialize();
    }
}
