package com.juliodias.primeiro_spring.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        LocalDateTime dataCriacao,
        List<ItemPedidoResponse> itens
) {}
