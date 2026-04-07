package Pratica;

public class Quadrado implements Forma {
    public double lado;

    @Override
    public double calculaArea() {
        return lado * lado;
    }

    @Override
    public String toString() {
        return "A área do quadrado é: " + lado;
    }
}
