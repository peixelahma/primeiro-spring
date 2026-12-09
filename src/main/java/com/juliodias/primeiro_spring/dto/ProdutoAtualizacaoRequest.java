package com.juliodias.primeiro_spring.dto;

import java.math.BigDecimal;

public record ProdutoAtualizacaoRequest(
        String nome,
        BigDecimal preco
) {
}
