package com.example.colegio.infra;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    public String generateToken(User user) {
        try {
            Algorithm alg = Algorithm.HMAC256("POO2");

            return JWT.create()
                    .withIssuer("Colégio API")
                    .withSubject(user.getUsername())
                    .withClaim("ROLE", user.getAuthorities().stream().toList().get(0).toString())
                    .withExpiresAt(getExpirationDate())
                    .sign(alg);
        } catch(JWTCreationException ex) {
            throw new RuntimeException("Erro ao gerar JWT.", ex);
        }
    }

    public String getSubject(String token) {
        try {
            Algorithm alg = Algorithm.HMAC256("POO2");
            return JWT.require(alg)
                    .withIssuer("Colégio API")
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException ex) {
            throw new RuntimeException("Token inválido ou expirado");
        }
    }

    private Instant getExpirationDate() {
        return LocalDateTime.now().plusHours(2L).toInstant(ZoneOffset.of("-03:00"));
    }
}
