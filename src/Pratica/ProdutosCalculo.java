package Pratica;

public class ProdutosCalculo {
    private String nome;
    private double preco;

    public ProdutosCalculo(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
