import java.util.Scanner;

public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tabuada, res, n;

        System.out.println("Deseja a tabuada de qual valor?");
        tabuada = sc.nextInt();
        while (tabuada != 0) {

            n = 1;

            while (n <= 10) {
                res = tabuada * n;
                System.out.println(tabuada + " x " + n + " = " + res);
                n += 1;


            }
            System.out.println("Deseja a tabuada de qual valor?");
            tabuada = sc.nextInt();

        }
        sc.close();


    }


}
