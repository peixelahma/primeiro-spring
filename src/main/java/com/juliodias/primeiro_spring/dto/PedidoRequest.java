package com.juliodias.primeiro_spring.dto;

import java.util.List;

public record PedidoRequest(
        List<ItemPedidoRequest> itens
) {

}
