import java.util.Scanner;

public class exefor05 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("CALCUNDO FATORIAL:");
        int f=1;


        System.out.println("Digite um número:");
        int N=sc.nextInt();

        for (int i=1;i<=N;i++){
            f=f*i;
            System.out.println(f);

        }
    }
}

