package com.juliodias.primeiro_spring.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime data;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedido> itemPedido = new ArrayList<>();

    protected Pedido() {}

    public void adicionarItem(ItemPedido item) {
        itemPedido.add(item);
        item.setPedido(this);
    }
}
