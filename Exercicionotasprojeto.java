import java.util.Scanner;

public class Exercicionotasprojeto {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println(" Digite a nota do Aluno ! Se Deseja sair do programa digite (-1) ");

            int nota = s.nextInt();

            if (nota == -1) {
                System.out.println("Obrigado por consultar as notas ebac!");
                break;
            }

            if (nota >= 7) {

                System.out.println("o aluno esta aprovado!");

            } else if (nota >= 5) {

                System.out.println("o aluno esta em recuperação");
            } else {

                System.out.println(" o Aluno esta reprovado");
            }

            System.out.println();


        }
    }
}
