package lista_exercicios_condicionais_segunda_lista;
import java.util.Scanner;

public class ex01 {
    static void main(String[] args) {

        int num;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        num = entrada.nextInt();

        if (num % 10 == 0) {
            System.out.println("O número é divisível por 10, 5 e 2");
        } else if (num % 5 == 0) {
            System.out.println("O número é divisível por 5");
        } else if (num % 2 == 0) {
            System.out.println("O número é divisível por 2");
        } else {
            System.out.println("O número não é divisível por 10, 5 ou 2");
        }
    }
}
