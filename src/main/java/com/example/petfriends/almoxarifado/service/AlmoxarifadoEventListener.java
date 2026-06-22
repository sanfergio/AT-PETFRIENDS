package com.example.petfriends.almoxarifado.service;

import com.example.petfriends.almoxarifado.model.ReservaEstoque;
import com.example.petfriends.almoxarifado.model.vo.LocalizacaoFisica;
import com.example.petfriends.almoxarifado.repository.ReservaEstoqueRepository;
import com.example.petfriends.events.PedidoReservaEstoqueEvent;
import com.example.petfriends.events.dto.ItemPedidoDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class AlmoxarifadoEventListener {

    private final ReservaEstoqueRepository repository;

    @KafkaListener(
            topics = "pedido.almoxarifado",
            groupId = "almoxarifado-group",
            containerFactory = "almoxarifadoKafkaListenerContainerFactory"
    )
    @Transactional
    public void reservarEstoque(PedidoReservaEstoqueEvent event) {
        log.info("Recebido evento para pedido {} com {} itens", event.getPedidoId(), event.getItens().size());

        for (ItemPedidoDTO item : event.getItens()) {
            ReservaEstoque reserva = new ReservaEstoque();
            reserva.setPedidoId(event.getPedidoId());
            reserva.setProdutoId(item.getProdutoId());
            reserva.setQuantidade(item.getQuantidade());
            reserva.setLocalizacao(new LocalizacaoFisica("A1", "B2", "C3"));
            repository.save(reserva);
        }
        log.info("Estoque reservado para pedido {}", event.getPedidoId());
    }
}