package exercicios_primeira_lista;

import java.util.Scanner;

public class ex02 {

    static void main(String[] args) {

        float raio;
        double area;
        double perimetro;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o raio do círculo: ");
        raio = entrada.nextFloat();

        area =(raio*raio)*3.14;

        System.out.println("A área do círculo é: " + area);

        perimetro = (2*raio*3.14);

        System.out.println("O perimetro do círculo é: " + perimetro);


    }
}
