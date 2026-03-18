package com.example.demo.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PiqueteDTO {
    private String nome;
    private int quantidadeGado;
    private List<CoordenadaDTO> coordenadas;

    @Override
    public String toString() {
        return "PiqueteDTO {" +
            "\n    nome='" + nome + '\'' +
            ", \n    quantidadeGado=" + quantidadeGado +
            ", \n    coordenadas=" + coordenadas +
            "\n}";
    }
}
