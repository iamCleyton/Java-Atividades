package exercicios_primeira_lista;
import java.util.Scanner;

public class ex05 {
    static void main(String[] args) {

        float salario_base;
        double salario_liquido;
        double comissao;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu salário base: ");
        salario_base = entrada.nextFloat();

        comissao = 0.05*salario_base;

        salario_liquido = salario_base+comissao;
        System.out.println("Sua comissão é de " + comissao + ", Então seu salário liquido passas a valer a " + salario_liquido);


    }
}
