package com.example.petfriends.transporte.model;

import com.example.petfriends.transporte.model.vo.EnderecoDestino;
import com.example.petfriends.transporte.model.StatusEntrega;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ordem_transporte")
@Getter @Setter @NoArgsConstructor
public class OrdemTransporte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long pedidoId;
    @Column(nullable = false, unique = true)
    private String codigoRastreio;
    @Enumerated(EnumType.STRING)
    private StatusEntrega status = StatusEntrega.AGUARDANDO_RETIRADA;
    @Embedded
    private EnderecoDestino endereco;
    private LocalDateTime dataPrevisaoEntrega;
    private LocalDateTime dataCriacao;

    public OrdemTransporte(Long pedidoId, EnderecoDestino endereco) {
        this.pedidoId = pedidoId;
        this.endereco = endereco;
        this.codigoRastreio = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.dataCriacao = LocalDateTime.now();
    }
    public void iniciarTransporte() {
        if (this.status != StatusEntrega.AGUARDANDO_RETIRADA)
            throw new IllegalStateException("Transporte só pode ser iniciado se estiver AGUARDANDO_RETIRADA");
        this.status = StatusEntrega.EM_TRANSITO;
    }
    public void concluirEntrega() {
        if (this.status != StatusEntrega.EM_TRANSITO)
            throw new IllegalStateException("Entrega só pode ser concluída se estiver EM_TRANSITO");
        this.status = StatusEntrega.ENTREGUE;
    }
}