package com.example.petfriends.almoxarifado.repository;

import com.example.petfriends.almoxarifado.model.ReservaEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReservaEstoqueRepository extends JpaRepository<ReservaEstoque, Long> {
    Optional<ReservaEstoque> findByPedidoId(Long pedidoId);
}