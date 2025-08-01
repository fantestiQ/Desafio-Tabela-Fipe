package br.com.desafio.tabelaFipe.demo.principal;

import br.com.desafio.tabelaFipe.demo.models.ModeloMarca;
import br.com.desafio.tabelaFipe.demo.models.ModeloVeiculo;
import br.com.desafio.tabelaFipe.demo.models.Veiculos;
import br.com.desafio.tabelaFipe.demo.service.ConsumoAPI;
import br.com.desafio.tabelaFipe.demo.service.ConverteDados;

import javax.swing.*;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private final String ENDERECO ="https://parallelum.com.br/fipe/api/v1/";
    private final String FINAL_ENDERECO= "/marcas";
    private Scanner leitura = new Scanner(System.in);
    ConverteDados conversor = new ConverteDados();
    ConsumoAPI consumo = new ConsumoAPI();


    public void exibeMenu() throws UnsupportedEncodingException {
        System.out.println("Digite qual veículo deseja consultar: ");
        var veiculo = leitura.nextLine();
        veiculo = URLEncoder.encode(veiculo,"UTF-8");
        String endereco = ENDERECO +veiculo+ FINAL_ENDERECO;
        String json = consumo.obterDados(endereco);

        var dados = conversor.obterLista(json, ModeloVeiculo.class);

        dados.stream()
                .sorted(Comparator.comparing(ModeloVeiculo::cod))
                .forEach(System.out::println);

        System.out.println("Informe o código da marca para consulta: ");
        var codMarca = leitura.nextInt();

        endereco = endereco + "/" + codMarca+"/modelos";
        json = consumo.obterDados(endereco);
        var modeloLista = conversor.obterDados(json, ModeloMarca.class);

        System.out.println("Modelos dessa marca:");

        modeloLista.modelos().stream()
                .sorted(Comparator.comparing(ModeloVeiculo::cod))
                .forEach(System.out::println);

        System.out.println("\n Digite um trecho do nome do carro a ser buscado");
        var nomeVeiculo = leitura.nextLine();

        List<ModeloVeiculo> modelosFiltrados = modeloLista.modelos().stream()
                .filter(n -> n.nome().toLowerCase().contains(nomeVeiculo.toLowerCase()))
                .collect(Collectors.toList());

        System.out.println("\n Modelos filtrados");
        modelosFiltrados.forEach(System.out::println);


        System.out.println("Digite por favor o código do modelo: ");
        var codModelo = leitura.nextLine();

        endereco= endereco +"/"+codModelo+"/anos";
        json = consumo.obterDados(endereco);

        List <ModeloVeiculo> anos = conversor.obterLista(json, ModeloVeiculo.class);
        List<Veiculos> veiculos = new ArrayList<>();

        for (int i = 0; i < anos.size(); i++) {
            var enderecoAnos = endereco + "/"+anos.get(i).cod();
            json = consumo.obterDados(enderecoAnos);
            Veiculos veiculos1 = conversor.obterDados(json, Veiculos.class);
            veiculos.add(veiculos1);
        }

        System.out.println("\n Todos os veiculos filtrados por ano: ");
        veiculos.forEach(System.out::println);


    }
}
