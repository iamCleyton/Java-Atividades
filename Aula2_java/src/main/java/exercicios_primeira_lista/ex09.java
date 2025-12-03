package exercicios_primeira_lista;
import java.util.Scanner;

public class ex09 {
    static void main(String[] args) {

        int anos;
        int meses;
        int dias;
        int totalDias;

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite sua idade em anos: ");
        anos = entrada.nextInt();

        System.out.print("Digite os meses: ");
        meses = entrada.nextInt();

        System.out.print("Digite os dias: ");
        dias = entrada.nextInt();

        totalDias = (anos * 365) + (meses * 30) + dias;

        System.out.println("Você tem aproximadamente " + totalDias + " dias de vida.");

    }
}
