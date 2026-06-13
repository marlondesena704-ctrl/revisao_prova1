import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 1;

        System.out.println("Informe o código do aluno: (Zero para encerrar) ");
        int codigo = sc.nextInt();
        while (codigo != 0) {

            double somaNota=0;
            while (n <= 3) {

                System.out.println("Informe a " + n + "° nota do aluno: ");
                double nota = sc.nextInt();
                somaNota = somaNota + nota;
                n += 1;
            }
            String situacao = " ";
            double media = somaNota / 3;
            if (media >= 7) {
                situacao = "Aprovado!!!";
            } else if (media >= 5) {
                situacao = "Exame.";
            } else if (media < 5) {
                situacao = "Reprovado.";
            }
            System.out.printf("Média do aluno: %.2f%n", media);
            System.out.println(situacao);

            System.out.println("Informe o código do aluno: (Zero para encerrar) ");
            codigo = sc.nextInt();
        }
        sc.close();

    }
}
