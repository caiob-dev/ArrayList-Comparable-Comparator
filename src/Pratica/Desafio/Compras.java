package Pratica.Desafio;

public class Compras implements Comparable<Compras>{
    private String descricao;
    private double valor;

    public Compras(String descricao, double valor) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Compras: descrição: " + descricao + "valor: " + valor;
    }

    @Override
    public int compareTo(Compras outraCompra) {
        return Double.valueOf(this.getValor()).compareTo(Double.valueOf(outraCompra.getValor()));
    }
}
