package com.example.petfriends.almoxarifado.model;

import com.example.petfriends.almoxarifado.model.vo.LocalizacaoFisica;
import com.example.petfriends.almoxarifado.model.StatusReserva;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "reserva_estoque")
@Getter @Setter @NoArgsConstructor
public class ReservaEstoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long pedidoId;
    private Long produtoId;
    private Integer quantidade;
    @Enumerated(EnumType.STRING)
    private StatusReserva status = StatusReserva.RESERVADO;
    @Embedded
    private LocalizacaoFisica localizacao;
    private LocalDateTime dataReserva;

    public void separar() {
        if (this.status != StatusReserva.RESERVADO)
            throw new IllegalStateException("Reserva só pode ser separada se estiver RESERVADO");
        this.status = StatusReserva.SEPARADO;
    }
    public void expedir() {
        if (this.status != StatusReserva.SEPARADO)
            throw new IllegalStateException("Reserva só pode ser expedida se estiver SEPARADO");
        this.status = StatusReserva.EXPEDIDO;
    }
}