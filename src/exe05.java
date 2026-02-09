import java.util.Locale;
import java.util.Scanner;

public class exe05 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Locale.setDefault(Locale.US);
        System.out.print("\n«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");
        System.out.print("Sistema de preçário interno:");
        System.out.print("«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");
        System.out.print("\n Digite o código da peça por gentileza:");
        int c1=sc.nextInt();
        System.out.print("\n Digite o código da segunda peça:");
        int c2=sc.nextInt();
        System.out.print("\n Quantidade de peças A:");
        int n1=sc.nextInt();
        System.out.print("\n Valor unitário peças A:");
        double v1=sc.nextDouble();
        System.out.print("\n Quantidade de peças B:");
        int n2 =sc.nextInt();
        System.out.print("\n Valor unitário peças B:");
        double v2=sc.nextDouble();

        double t=(n1*v1)+(n2 *v2);

        System.out.print("\n«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");

        System.out.printf("O preço da peça será de %.2f",t);
        System.out.print("\n«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");

        sc.close();




    }
}

