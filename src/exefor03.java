import java.util.Locale;
import java.util.Scanner;

public class exefor03 {
    public static void main(String[]args){
        Locale.setDefault(Locale.US);
        Scanner sc=new Scanner(System.in);


        System.out.println("Digite quantas vezes reproduzir a questão:");
        int N= sc.nextInt();;

        System.out.print("«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");

        for (int i=0;i<N;i++){

            System.out.println("\nPrimeiro peso:");
            double D1=sc.nextDouble();
            System.out.println("Segundo peso:");
            double D2= sc.nextDouble();
            System.out.println("Terceiro peso:");
            double D3= sc.nextDouble();

            double s1=D1*2;
            double s2=D2*3;
            double s3=D3*5;
            double m=Math.abs(s1+s2+s3)/10;

            System.out.print("«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");

            System.out.printf("\nMÉDIA:%.2f",m);
            System.out.print("\n------------------------------------------------");


        }
        sc.close();

    }
}

