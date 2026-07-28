import java.util.Scanner;

public class MediaEstudos {
    public static void main(String[] args){
        
        Scanner entrada = new Scanner(System.in);

        double horas;
        double soma = 0;
        double media;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Digite as horas de estudo da aluno " + i + ": ");
            horas = entrada.nextDouble();

            while (horas < 0) {
                System.out.println("Valor inválido! Digite novamento.");
                System.out.print("Digite as horas de estudo da aluno " + i + ": ");
                horas = entrada.nextDouble();
                
            }
            soma =+ horas;
        }
        media = soma / 3;

        System.out.printf("Média de horas estudadas: %.2f horas%n", media);

        if (media < 1) {
            System.out.println("Turma pouco dedicada.");
        } else if (media <= 2) {
            System.out.println("Turma dedicada.");
        } else {
            System.out.println("turma expecional");
        }
        entrada.close();
    }
}