package exercicios_primeira_lista;
import java.util.Scanner;
public class ex06 {
    static void main(String[] args) {
        int num1;
        int num2;
        int x;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira um número: ");
        num1 = entrada.nextInt();

        System.out.println("Insira um outro número: ");
        num2 = entrada.nextInt();

        System.out.println("O primeiro número digitado foi: " + num1 + " e o segundo " + num2);

        x= num1;

        num1 = num2;
        num2 = x;

        System.out.println("Agora o primeiro número vale: " + num1 + " e o segundo " + num2);

    }

}

