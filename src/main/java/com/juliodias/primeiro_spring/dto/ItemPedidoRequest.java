package com.juliodias.primeiro_spring.dto;

public record ItemPedidoRequest(
        Long produtoId,
        Integer quantidade
) {
}
