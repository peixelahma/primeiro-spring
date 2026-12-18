package com.juliodias.primeiro_spring.controller;

import com.juliodias.primeiro_spring.dto.PedidoRequest;
import com.juliodias.primeiro_spring.dto.PedidoResponse;
import com.juliodias.primeiro_spring.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse cadastraProdutos(@Valid @RequestBody PedidoRequest pedidoRequest) {

        return pedidoService.cadastrar(pedidoRequest);
    }
}
