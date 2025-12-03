package exercicios_primeira_lista;

import java.util.Scanner;

public class ex04 {
    static void main(String[] args) {

        float n1;
        float n2;
        float n3;
        float media;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a primeira nota que tem peso 2: ");
        n1 = entrada.nextFloat();

        System.out.println("Digite a segunda nota que tem peso 3: ");
        n2 = entrada.nextFloat();

        System.out.println("Digite a terceira nota que tem peso 5: ");
        n3 = entrada.nextFloat();

        media = (n1*2 + n2*3 + n3*5)/10;

        System.out.println("A média das notas levando em consideração os pesos é: " + media);
    }

}
