package com.juliodias.primeiro_spring.dto;

public record ItemPedidoResponse(
        Long produtoId,
        String nomeProduto,
        Integer quantidade,
        double precoUnitario
) {
}
