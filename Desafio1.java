import java.util.Scanner;


public class Desafio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("digite o primeiro numero para leitura: ");
        int n1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        int n2 = entrada.nextInt();

        System.out.print("Digite o terceiro numero: ");
        int n3 = entrada.nextInt();

        int soma = n1 + n2 + n3;

        int produto = n1 * n2 * n3;

        if (n1 > n2 && n1 > n3){
            System.out.println("O numero " + n1 + " é o maior.");
        
        } else if (n2 > n1 && n2 > n3){
            System.out.println("O numero " + n2 + " é o maior.");
        
        } else {
            System.out.println("O numero " + n3 + " é o maior.");
        }

        if (n1 < n2 && n1 < n3){
            System.out.println("O numero " + n1 + " é o menor.");
        } else if (n2 < n1 && n2 < n3){
            System.out.println("O numero " + n2 + " é o menor");
        } else {
            System.out.println("O numero " + n3 + " é o menor");
        }

        System.out.println("A soma dos valores é " + soma + "!!");
        System.out.println("O Produto dos valores é " + produto + "!!");

        System.out.println("Fim do Programa!!!");

        entrada.close();
    }
    
}
