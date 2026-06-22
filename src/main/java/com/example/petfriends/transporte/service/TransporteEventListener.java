package com.example.petfriends.transporte.service;

import com.example.petfriends.events.PedidoDespachoTransporteEvent;
import com.example.petfriends.transporte.model.OrdemTransporte;
import com.example.petfriends.transporte.repository.OrdemTransporteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransporteEventListener {

    private final OrdemTransporteRepository repository;

    @KafkaListener(
            topics = "pedido.transporte",
            groupId = "transporte-group",
            containerFactory = "transporteKafkaListenerContainerFactory"
    )
    @Transactional
    public void processarDespacho(PedidoDespachoTransporteEvent event) {
        log.info("Recebido evento de despacho para pedido {}", event.getPedidoId());

        OrdemTransporte ordem = new OrdemTransporte(
                event.getPedidoId(),
                event.getEndereco()
        );
        ordem.setDataPrevisaoEntrega(ordem.getDataCriacao().plusDays(5));
        repository.save(ordem);

        log.info("Ordem de transporte criada com código {}", ordem.getCodigoRastreio());
    }
}