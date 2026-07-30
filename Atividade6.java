import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);

         System.out.println("Digite o valor de 'n'");
        int n =  scanner.nextInt();
        int numero = 1;

        for (int i = 1; i <= n; i++){
         for (int j = 0; j < i; j++){
            System.out.print(numero);
            numero++;

         }
         System.out.println();
        }

        scanner.close();
        
    }
}
