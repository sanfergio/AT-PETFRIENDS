package com.example.petfriends.events;

import com.example.petfriends.events.dto.ItemPedidoDTO;
import com.example.petfriends.transporte.model.vo.EnderecoDestino;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class PedidoDespachoTransporteEvent {
    private final Long pedidoId;
    private final EnderecoDestino endereco;
    private final List<ItemPedidoDTO> itens;
    private final LocalDateTime ocorridoEm = LocalDateTime.now();
}