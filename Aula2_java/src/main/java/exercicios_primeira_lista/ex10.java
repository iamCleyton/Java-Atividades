package exercicios_primeira_lista;
import java.util.Scanner;

public class ex10 {
    static void main(String[] args) {

        double salario_base;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu salário base: ");
        salario_base = entrada.nextFloat();

        System.out.println("Seu salario novo passa a valer: " + ((salario_base*0.15)+salario_base));

    }
}