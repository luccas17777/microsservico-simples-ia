package com.example.microsservicosimplesia.config.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, JwtDecoder jwtDecoder) throws Exception{
        return http.csrf(csrf -> csrf.disable()) //CSRF é um tipo de ataque. o agente desabilitou essa proteção porque estamos trabalhando com uma API REST stateless.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //Em uma aplicação tradicional, o servidor pode guardar informações de que determinado usuário já está autenticado. Com STATELESS, cada requisição precisa apresentar seu próprio token.
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated()) //anyRequest(): qualquer requisição da aplicação. authenticated(): precisa estar autenticada.
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.decoder(jwtDecoder))).build(); //1. Recebe a requisição.2. Procura o token Bearer no cabeçalho.3. Utiliza o JwtDecoder para validar o token. 4. Se estiver válido, permite que a requisição prossiga.O .build() finaliza a configuração e constrói a cadeia de filtros.
    }

    @Bean
    JwtDecoder jwtDecoder(@Value("${app.security.jwt-secret}") String secretBase64){
        byte[] keyByte = Base64.getDecoder().decode(secretBase64);
        SecretKey key = new SecretKeySpec(keyByte, "HmacSHA256");

        return NimbusJwtDecoder.withSecretKey(key)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }


}
