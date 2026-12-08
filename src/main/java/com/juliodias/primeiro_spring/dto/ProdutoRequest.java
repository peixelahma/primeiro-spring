package com.juliodias.primeiro_spring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(
        @NotBlank(message = "O nome é obrigatório e não pode conter apenas espaços")
        @Size(min = 3, max = 80)
        String nome,

        @Positive(message = "O preço deve ser maior que zero")
        double preco
) {}
