package exercicios_primeira_lista;

import java.util.Scanner;

public class ex01 {
    static void main(String[] args) {

        int num1;
        int num2;
        float soma;
        float subt;
        float mult;
        float div;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        num1 = entrada.nextInt();

        System.out.println("Digite um outro número: ");
        num2 = entrada.nextInt();

        soma = num1+num2;
        subt = num1-num2;
        mult = num1*num2;
        div =  num1/num2;

        System.out.println("A soma entre os números digitados é: " + soma);
        System.out.println("A subtração entre os números digitados é: " + subt);
        System.out.println("A multiplicação entre os números digitados é: " + mult);
        System.out.println("A divisão entre os números digitados é: " + div);
    }
}
