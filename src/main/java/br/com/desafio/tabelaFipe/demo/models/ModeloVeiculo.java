package br.com.desafio.tabelaFipe.demo.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModeloVeiculo(@JsonAlias("codigo") Integer cod,
                            @JsonAlias("nome") String nome) {
}
