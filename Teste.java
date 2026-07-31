import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite um mês do ano: ");
        int mes = scanner.nextInt();
        while (mes > 12) {
            System.out.println("Mês invalido digite novamente:");
            mes = scanner.nextInt();
            
        }

        System.out.println(("Digite um dia do Mẽs: "));
        int dia = scanner.nextInt();

        if ( mes == 12){
            if ( dia >= 21) {
                System.out.println("Verão");
                
            } else {
                System.out.println("Primavera");
            }

        } else if ( mes <= 2){
            if (dia > 28) {
                System.out.println("Dia invalido");
                dia = scanner.nextInt(); 
            } else {
                System.out.println("Verão");
            }

        } else if ( mes == 3){
            if ( dia >= 21){
                System.out.println("Outono");

            } else {
                System.out.println("Verão");
            }

        }  else if (mes == 6) {
            if (dia >=20) {
                System.out.println("Outono");
                
            }  else {
                System.out.println("Inverno");
            }
        } else if ( mes == 7 || mes == 8  ){
            System.out.println("Inverno");
        } else if (mes == 9) {
            if (dia <= 22) {
                System.out.println("Inverno");
                
            } else {
                System.out.println("Primavera");
            }
            
        } else if (mes == 10 || mes == 11) {
            System.out.println("Primavera");
            
        }
        
        else {
            System.out.println("Mẽs invalido");
        }



        scanner.close();

    }
}
