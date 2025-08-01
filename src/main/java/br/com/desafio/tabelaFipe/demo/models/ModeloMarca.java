package br.com.desafio.tabelaFipe.demo.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public record ModeloMarca(List <ModeloVeiculo> modelos) {
}
