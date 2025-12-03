package testandovariaveis;

import java.util.Scanner;

public class Exemplo_3 {
    static void main(String[] args) {

        float n1;
        float n2;
        float n3;
        float media;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digita a primeira nota: ");
        n1 = entrada.nextFloat();

        System.out.println("Digita a segunda nota: ");
        n2 = entrada.nextFloat();

        System.out.println("Digita a teceira nota: ");
        n3 = entrada.nextFloat();

        media = (n1+n2+n3)/3;

        System.out.printf("A média das notas é: %.2f" , media);

        System.out.println();
        System.out.println();

        if (media>=6){
            System.out.println("Vc está aprovado!");
        } else if (media>=5) {
            System.out.println("Vc está de recuperação");
        } else {
            System.out.println("Vc está reprovado!");
        }

    }
}
