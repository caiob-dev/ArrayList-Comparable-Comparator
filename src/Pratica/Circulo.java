package Pratica;

public class Circulo implements Forma{
    public double raio;

    @Override
    public double calculaArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "A área do círculo é: " + raio;
    }
}
