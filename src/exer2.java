import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n=1;
        int somaPar=0;
        int qtdImpar=0;

        while (n<=6) {
            System.out.println("Digite um valor: ");
            int valor = sc.nextInt();
            if(valor%2==0){

                somaPar=somaPar+valor;
            }else{
                qtdImpar++;
            }
            n+=1;

        }
        System.out.println("Soma dos valores pares: "+somaPar);
        System.out.println("Quantidade de valores ímpares: "+qtdImpar);
        sc.close();
    }

}
