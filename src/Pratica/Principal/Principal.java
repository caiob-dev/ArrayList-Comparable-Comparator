package Pratica.Principal;

import Pratica.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa pessoa1 = new Pessoa("Caio", 22);
        Pessoa pessoa2 = new Pessoa("Manu", 22);
        Pessoa pessoa3 = new Pessoa("Jean", 22);

        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);

//        System.out.println("Tamanho da lista: " + listaDePessoas.size());
//        System.out.println("Primeira pessoa da lista: " + listaDePessoas.get(0));
//        System.out.println(listaDePessoas);

        ArrayList<Produto> listaDeProdutos = new ArrayList<>();

        Produto produto1 = new Produto("Sabão", 8.00, 5);
        Produto produto2 = new Produto("Papel", 2.00, 5);

        listaDeProdutos.add(produto1);
        listaDeProdutos.add(produto2);

        System.out.println("Tamanho da lista: " + listaDeProdutos.size());
        System.out.println("Segundo produto da lista: " + listaDeProdutos.get(1));

        for (Produto produto : listaDeProdutos) {
            System.out.println(produto);
        }

        Produto celular = new Produto("Celular", 1000.0, 1);
        System.out.println(celular);

        ProdutoPerecivel arroz = new ProdutoPerecivel("Arroz", 5.00, 1, "06/06/2026");
        System.out.println(arroz);

        //Crie um ArrayList de strings e utilize um loop foreach para percorrer e imprimir cada elemento da lista.
        ArrayList<String> nomes = new ArrayList<>();

        nomes.add("A");
        nomes.add("B");
        nomes.add("C");

        for(String nome : nomes) {
            System.out.println("Nome: " + nome);
        }
        nomes.forEach(nome -> System.out.println("Nome: " + nome));

//        Animal animal = (Animal) cachorro;

        Animal animal = new Cachorro();
        if(animal instanceof Cachorro) {
            Cachorro cachorro = (Cachorro) animal;
            System.out.println(cachorro);
        } else {
            System.out.println("O objeto não é um cachorro!");
        }

        ProdutosCalculo produtoC1 = new ProdutosCalculo("Borracha", 3.00);
        ProdutosCalculo produtoC2 = new ProdutosCalculo("Caneta", 5.00);

        ArrayList<ProdutosCalculo> listaProdutos = new ArrayList<>();
        listaProdutos.add(produtoC1);
        listaProdutos.add(produtoC2);

        double somaPreco = 0;

        for(ProdutosCalculo produto : listaProdutos) {
            somaPreco+= produto.getPreco();
        }

        double precoMedio = somaPreco / listaProdutos.size();
        System.out.println("Preço médio: " + precoMedio);


        Circulo circulo =  new Circulo();
        circulo.raio = 5;

        Quadrado quadrado = new Quadrado();
        quadrado.lado = 2;

        ArrayList<Forma> listaFormas = new ArrayList<>();
        listaFormas.add(circulo);
        listaFormas.add(quadrado);

        for (Forma formas : listaFormas) {
            System.out.println("A área é: " + String.format("%.2f",formas.calculaArea()));
        }

        ContaBancaria conta1 = new ContaBancaria(1234, 250.00);
        ContaBancaria conta2 = new ContaBancaria(2345, 370.00);
        ContaBancaria conta3 = new ContaBancaria(3456, 150.00);
        ContaBancaria conta4 = new ContaBancaria(4567, 5000.00);

        ArrayList<ContaBancaria> contasBanc = new ArrayList<>();
        contasBanc.add(conta1);
        contasBanc.add(conta2);
        contasBanc.add(conta3);
        contasBanc.add(conta4);

        ContaBancaria contaMaiorSaldo = contasBanc.get(0);
        for(ContaBancaria conta : contasBanc) {
            if(conta.getSaldo() > contaMaiorSaldo.getSaldo()) {
                contaMaiorSaldo = conta;
            }
        }

        System.out.println("O maior saldo é de: " + contaMaiorSaldo.getSaldo() + ", no número de conta: " + contaMaiorSaldo.getNumeroDaConta());

        //Crie uma lista de números inteiros e utilize o método Collections.sort para ordená-la em ordem crescente. Em seguida, imprima a lista ordenada.
        ArrayList<Integer> numeros = new ArrayList<Integer>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(7);
        numeros.add(5);

        Collections.sort(numeros);
        System.out.println("Número na ordem crescente: " + numeros);

        ArrayList<Titulo> listaTitulos = new ArrayList<>();
        listaTitulos.add(new Titulo("Title"));
        listaTitulos.add(new Titulo("Título"));
        listaTitulos.add(new Titulo("Area"));

        Collections.sort(listaTitulos);

        Collections.sort(listaTitulos);
           for(Titulo titulos : listaTitulos) {
               System.out.println("Título ordenados: " + titulos);
           }

           //Crie uma lista utilizando a interface List e instancie-a tanto como ArrayList quanto como LinkedList.
           // Adicione elementos e imprima a lista, mostrando que é possível trocar facilmente a implementação.

//        List<String> teste = new ArrayList<>();
//
//           teste.add("Teste");
//        teste.add("Testa");
//        teste.add("Testo");
//        teste.forEach(test -> System.out.println("Com List e array: " + test));
//
//        List<String> testando = new LinkedList<>();
//        testando.add("Teste");
//        testando.add("Testa");
//        testando.add("Testo");
//
//        testando.forEach(testa -> System.out.println("Com List e LinkedList: " + testa));

        List<String> listaPolimorfica;
        listaPolimorfica = new ArrayList<>();
        listaPolimorfica.add("Opa");
        listaPolimorfica.add("Eai");

        System.out.println("Lista polimórfica ArrayList: " + listaPolimorfica);

        List<String> listaPolimorfica2 = new LinkedList<>();
        listaPolimorfica2.add("Oi");

        System.out.println("Lista polimórfica LinkedList: " + listaPolimorfica2);
    }
}
