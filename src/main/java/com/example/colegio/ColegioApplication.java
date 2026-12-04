package com.example.colegio;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info (
                title = "API Colégio",
                version = "2.0",
                description = "Documentação da API de colégio",
                contact = @Contact(name = "suporte", email = "bernardo.alves8400@gmail.com")
        )
)
@SpringBootApplication
public class ColegioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ColegioApplication.class, args);
    }

}
