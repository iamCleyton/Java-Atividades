package exercicios_primeira_lista;

import java.util.Scanner;

public class ex03 {
    static void main(String[] args) {

        double base;
        double altura;
        double area;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o valor da base do triângulo: ");
        base = entrada.nextDouble();

        System.out.println("Digite o valor da altura do triângulo: ");
        altura = entrada.nextDouble();

        area = (base*altura)/2;

        System.out.println("A área do triângulo é: " + area);

    }
}
