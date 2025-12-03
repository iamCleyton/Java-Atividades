package lista_exercicios_condicionais_segunda_lista;
import java.util.Scanner;

public class ex04 {
    static void main(String[] args) {

        int idade;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe sua idade: ");
        idade = entrada.nextInt();

        if(idade <16) {
            System.out.println("Não eleitor");
        } else if((idade >= 16) && (idade <=18) || (idade>= 65))  {
            System.out.println("Eleitor facultativo");
        } else {
            System.out.println("Eleitor obrigatório");
        }

    }
}
