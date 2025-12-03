package exercicios_primeira_lista;
import java.util.Scanner;

public class ex07 {
    static void main(String[] args) {

        double deposito_mensal;
        double juros;
        double taxa_juros;
        double montante;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Qual o depósito mensal que você irá realizar: ");
        deposito_mensal = entrada.nextDouble();

        System.out.println("Qual a taxa de juros %, escreva o número inteiro: ");
        juros = entrada.nextDouble();

        taxa_juros = juros/100;

        montante = (taxa_juros*deposito_mensal+deposito_mensal)*12;

        System.out.println("O montate depois de 12 meses será de: " + montante);
    }
}
