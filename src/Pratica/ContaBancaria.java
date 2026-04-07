package Pratica;

//Crie uma classe ContaBancaria com propriedades como número da conta e saldo.
// Em seguida, crie uma lista de contas bancárias com diferentes saldos.
// Utilize um loop para encontrar e imprimir a conta com o maior saldo.

public class ContaBancaria {
    private int numeroDaConta;
    private double saldo;

    public ContaBancaria(int numeroDaConta, double saldo) {
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }
}
