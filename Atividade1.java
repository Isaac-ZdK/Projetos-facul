import java.util.Scanner;


public class Atividade1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.err.println("Digite o primeiro número: ");
        int n1 = scanner.nextInt();

        System.err.println("Digite o segundo número: ");
        int n2 = scanner.nextInt();

        int resposta = n1 + n2;

        System.out.println("A soma dos seus dois números é: " + resposta + "!");

        scanner.close();
    
    }
}