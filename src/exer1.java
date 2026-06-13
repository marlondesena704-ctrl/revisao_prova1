import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n=1;
        int pos=0;

        while (n<=5) {

            System.out.println("Informe um valor: ");
            int valor = sc.nextInt();
            if(valor>0){
                pos++;
            }
            n+=1;

        }
        System.out.println("Quantidade de valores positivos: "+pos);
        sc.close();
    }
}
