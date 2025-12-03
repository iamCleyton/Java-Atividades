package lista_exercicios_condicionais_segunda_lista;
import java.util.Scanner;

public class ex03 {
    static void main(String[] args) {

        int saldo_medio;
        double valor_credito;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu saldo médio: ");
        saldo_medio = entrada.nextInt();

        if((saldo_medio >= 0) && (saldo_medio <=500)) {
            System.out.println("Nenhum crédito");
        } else if((saldo_medio >= 501) && (saldo_medio <=1000)) {
            valor_credito = saldo_medio*0.3;
            System.out.println("O salário médio é: " + saldo_medio + " e o valor do crédito com 30% aplicado é: " + valor_credito);
        } else if((saldo_medio >= 1001) && (saldo_medio <=3000)) {
            valor_credito = saldo_medio*0.4;
            System.out.println("O salário médio é: " + saldo_medio + " e o valor do crédito com 40% aplicado é: " + valor_credito);
        } else {
            valor_credito = saldo_medio*0.5;
            System.out.println("O salário médio é: " + saldo_medio + " e o valor do crédito com 50% aplicado é: " + valor_credito);
        }
    }
}
