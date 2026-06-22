package com.example.petfriends.events;

import com.example.petfriends.events.dto.ItemPedidoDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class PedidoReservaEstoqueEvent {
    private final Long pedidoId;
    private final List<ItemPedidoDTO> itens;
    private final LocalDateTime ocorridoEm = LocalDateTime.now();
}