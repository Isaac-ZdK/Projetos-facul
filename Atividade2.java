import java.util.Scanner;

public class Atividade2 {
  public static void main(String[] args) {
    Scanner scanner =  new Scanner(System.in);

    System.out.println("Digite o primeiro numero: ");
    int n1 = scanner.nextInt();

    System.out.println("Digite o segundo numero: ");
    int n2 = scanner.nextInt();

   if (n1 > n2){
    System.out.println(n1 + " possui o valor maior");
} else if (n2 > n1) {
        System.out.println(n2 + " possui o valor maior");
    } else {
        System.out.println("Os valores são iguais");
        
    }

  }  
}
