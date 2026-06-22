package com.example.petfriends.events.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedidoDTO {
    private Long produtoId;
    private Integer quantidade;
}