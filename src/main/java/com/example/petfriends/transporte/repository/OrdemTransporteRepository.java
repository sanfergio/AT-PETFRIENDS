package com.example.petfriends.transporte.repository;

import com.example.petfriends.transporte.model.OrdemTransporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrdemTransporteRepository extends JpaRepository<OrdemTransporte, Long> {
    Optional<OrdemTransporte> findByPedidoId(Long pedidoId);
}