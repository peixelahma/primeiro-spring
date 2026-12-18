package com.juliodias.primeiro_spring.service;

import com.juliodias.primeiro_spring.common.ProdutoNaoEncontradoException;
import com.juliodias.primeiro_spring.dto.ItemPedidoRequest;
import com.juliodias.primeiro_spring.dto.PedidoRequest;
import com.juliodias.primeiro_spring.entity.ItemPedido;
import com.juliodias.primeiro_spring.entity.Pedido;
import com.juliodias.primeiro_spring.entity.Produto;
import com.juliodias.primeiro_spring.repository.PedidoRepository;
import com.juliodias.primeiro_spring.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PedidoService {

    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;


    public PedidoService(ProdutoRepository produtoRepository, PedidoRepository pedidoRepository) {
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional
    public void cadastrar(PedidoRequest pedidoRequest) {

        Pedido pedido = new Pedido();
        pedido.setDataCriacao(LocalDateTime.now());

        // percurso de uma lista
        for (ItemPedidoRequest itens : pedidoRequest.itens()) {

            Optional<Produto> optional = produtoRepository.findById(itens.produtoId());

            Produto produto = optional.orElseThrow(
                    () -> new ProdutoNaoEncontradoException("Produto não encontrado")
            );

            ItemPedido itemPedido = new ItemPedido(produto, itens.quantidade());
            pedido.adicionarItem(itemPedido);
        }
        pedidoRepository.save(pedido);
    }
}
