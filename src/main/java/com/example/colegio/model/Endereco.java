package com.example.colegio.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Endereco {
    private String complemento;
    @NotBlank
    private String bairro;
    @NotBlank
    @Size(min = 8, max = 9, message = "CEP inválido")
    private String cep;
    @NotBlank
    private String numero;
    @NotBlank
    private String cidade;
    @NotBlank
    @Size(max = 2, min = 2)
    private String uf;
}
