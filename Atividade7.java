import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int aprovados =  0;
        int reprovados = 0;

        System.out.println("Digite a quantidade de alunos que deseja registrar: ");
        int alunos = scanner.nextInt();

        for (int i = 1 ; i <= alunos; i++){
                System.out.println("\nAluno " + i);

                System.out.println("Digite a primeira nota:");
                double nota1 =  scanner.nextDouble();
                while (nota1 < 0 || nota1 > 10) {
                    System.out.println("Digite um valor válido entre 0 e 10!!");
                    nota1 = scanner.nextDouble();
                    
                }

                System.out.println("Digite a segunda nota:");
                double nota2 =  scanner.nextDouble();
                while (nota2 < 0 || nota2 > 10) {
                    System.out.println("Digite um valor válido entre 0 e 10!!"); 
                    nota2 =  scanner.nextDouble();
                }

                System.out.println("Digite a terceira nota:");
                double nota3 =  scanner.nextDouble();
                while (nota3 < 0 || nota3 > 10) {
                    System.out.println("Digite um valor válido entre 0 e 10!!");
                    nota3 = scanner.nextDouble();
                }

        
        double menornota = nota1;

        if (menornota > nota2){
            menornota =  nota2;
        } 
        
        if (menornota > nota3){
            menornota = nota3;
        }

        double media = ((nota1 + nota2 + nota3) -  menornota) / 2;
    

        if (media >= 7){
            System.out.println("Aluno aprovado.");
            aprovados++;
        } else { 
            System.out.println("Aluno reprovado.");
            reprovados++;
        }



    }

    double PorcentAprovados =  ((double) aprovados / alunos) * 100;
    double PorcentReprovados = ((double) reprovados /  alunos) * 100;


        System.out.println("Porcentagem de alunos aprovados: " + PorcentAprovados + "%");
        System.out.println("Porcentagem de Alunos Reprovados: " + PorcentReprovados + "%");
        scanner.close();
    }
}
