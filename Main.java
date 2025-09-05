package org.example;
public class Main {
    public static void main(String[] args) {
        FIGURA cuadrado = new Cuadrado(5);
        FIGURA circulo = new Circulo(3);

        System.out.println("Cuadrado:");
        System.out.println("Área: " + cuadrado.calcularArea());
        System.out.println("Perímetro: " + cuadrado.calcularPerimetro());

        System.out.println("\nCírculo:");
        System.out.println("Área: " + circulo.calcularArea());
        System.out.println("Perímetro: " + circulo.calcularPerimetro());
    }
}
