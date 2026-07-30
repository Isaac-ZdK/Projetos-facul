import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);

        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

        if ( idade  >= 6 && idade <= 8 ){
            System.out.println("Sua categoria é Infantil A");
        } else if ( idade >= 9 && idade <= 12) {
            System.out.println("Sua categaoria é Infantil B");
        } else if ( idade >= 13 && idade <= 14){
            System.out.println("Sua categoria é Juvenil A");
        } else if ( idade >= 15 && idade <= 18){
            System.out.println("Sua categoria é Juvenil B");
        } else { 
            System.out.println("Você não possui os requisitos de idade necessarios para jogar");

        }
        
        scanner.close();

    }
}
