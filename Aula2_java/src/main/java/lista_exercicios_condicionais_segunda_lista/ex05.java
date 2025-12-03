package lista_exercicios_condicionais_segunda_lista;
import java.util.Scanner;

public class ex05 {
    static void main(String[] args) {

        int prato;
        int sobremesa;
        int bebida;
        int soma_caloria;

        Scanner entrada = new Scanner(System.in);

        System.out.println("****Pratos****");
        System.out.println("1 - Vegetariano");
        System.out.println("2 - Peixe");
        System.out.println("3 - Frango");
        System.out.println("4 - Carne");
        System.out.println("Escolha um prato: ");
        prato = entrada.nextInt();

        System.out.println("****Sobremesas****");
        System.out.println("1 - Abacaxi");
        System.out.println("2 - Sorvete diet");
        System.out.println("3 - Mouse Diet");
        System.out.println("4 - Mouse Chocolate");
        System.out.println("Escolha uma sobremesa: ");
        sobremesa = entrada.nextInt();

        System.out.println("****Bebida****");
        System.out.println("1 - Chá");
        System.out.println("2 - Suco de Laranja");
        System.out.println("3 - Suco de melão");
        System.out.println("4 - Refrigerante diet");
        System.out.println("Escolha uma bebida: ");
        bebida = entrada.nextInt();

        switch (prato) {
            case 1:prato = 180; break;
            case 2:prato = 230; break;
            case 3:prato = 250; break;
            case 4:prato = 350;
        }

        switch (sobremesa) {
            case 1:sobremesa = 75; break;
            case 2:sobremesa = 110; break;
            case 3:sobremesa = 170; break;
            case 4:sobremesa = 200;
        }

        switch (bebida) {
            case 1:bebida = 20; break;
            case 2:bebida = 70; break;
            case 3:bebida = 100; break;
            case 4:bebida = 65;
        }

        soma_caloria = prato+sobremesa+bebida;
        System.out.println();
        System.out.println("O total de calorias dos itens é: " + soma_caloria);

    }
}
