package com.example.petfriends.almoxarifado.model.vo;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Embeddable
@Getter @NoArgsConstructor @AllArgsConstructor @ToString
public class LocalizacaoFisica {
    private String corredor;
    private String prateleira;
    private String posicao;
}