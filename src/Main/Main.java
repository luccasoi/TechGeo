package Main;

import cilindro.Cilindro;
import circulo.Circulo;
import ponto.Ponto;

public class Main {
    public static void main(String[] args) {
        Ponto ponto;

        //cilindro

        ponto = new Ponto(2,-3);
        Cilindro cilindro = new Cilindro(8,2,ponto);
        System.out.println("Area: " + cilindro.calcularArea());
        System.out.println("Volume: " + cilindro.calcularArea());

        // Circulo

        ponto = new Ponto(-4,10);
        Circulo circulo = new Circulo(10,ponto);
        System.out.println("Area: " + circulo.calcularArea());
    }
}
