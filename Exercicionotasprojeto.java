import java.util.Scanner;

public class Exercicionotasprojeto {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println(" Digite a primeira nota do Aluno ! Se Deseja sair do programa digite (-1) ");


            int nota1 = input.nextInt();
            if (nota1 == -1) {

                System.out.println("Obrigado por encerrar o programa Ebac grade point average!");

                break;
            }

            System.out.print("Digite a segunda nota do aluno!");

            int nota2 = input.nextInt();

            System.out.print("Digite a terceira nota do aluno!");

            int nota3 = input.nextInt();

            System.out.print("Digite a quarta nota do aluno!");

            int nota4 = input.nextInt();

            double media = (nota1 + nota2 + nota3 + nota4) / 4.0;

            Boolean aprovado = media >= 7;
            Boolean Recuperação = media >= 5 && media < 7;
            boolean reprovado = media < 5;



            System.out.println("A media do aluno é " + media);

            if (aprovado) {
                System.out.println("O aluno foi aprovado!");

            } else if (Recuperação) {

                System.out.println("O aluno Está em recuperação");
            } else if (reprovado) {

                System.out.println(" O aluno está reprovado! ");
            }


        }
    }
}
