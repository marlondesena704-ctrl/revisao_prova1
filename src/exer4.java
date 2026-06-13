import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 1;
        int qtdAdulto = 0, qtdAdolescente = 0;
        int somaIdadeAdulto = 0, somaIdadeAdolescente = 0, mediaIdadeAdulto = 0, mediaIdadeAdolescente = 0;
        while (n <= 6) {

            System.out.println("Informe a faixa: (1 para Adulto; 2 para Adolescente)");
            int faixa = sc.nextInt();

            System.out.println("Informe a idade: ");
            int idade = sc.nextInt();

            if (faixa == 1) {
                qtdAdulto++;
                somaIdadeAdulto = somaIdadeAdulto + idade;

            } else {
                qtdAdolescente++;
                somaIdadeAdolescente = somaIdadeAdolescente + idade;
            }
            n += 1;
        }
        if (qtdAdulto > 0) {
            mediaIdadeAdulto = somaIdadeAdulto / qtdAdulto;
            System.out.println("Quantidade de adultos: "+qtdAdulto);
            System.out.println("Média de idade dos Adultos: "+mediaIdadeAdulto);
        } else {
            System.out.println("Nenhum Adulto foi encontrado.");
        }
        if (qtdAdolescente > 0) {
            mediaIdadeAdolescente = somaIdadeAdolescente / qtdAdolescente;
            System.out.println("Quantidade de adolescentes: "+qtdAdolescente);
            System.out.println("Média de idade dos Adolescentes: "+mediaIdadeAdolescente);
        } else {
            System.out.println("Nenhum Adolescente foi encontrado.");
        }
        sc.close();
    }
}
