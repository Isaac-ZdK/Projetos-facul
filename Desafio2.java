    import java.util.Scanner;
    
    public class Desafio2{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int soma = 0;  

        for (int i = 1; i <= 5; i++){
        System.out.println("digite o numero " + i + ": ");
        int numero = entrada.nextInt();
        soma = soma + numero;
            
        }
        
        System.out.println("A soma é: " + soma);

        System.out.println("Fim do Programa!!!");
    }
    
    }