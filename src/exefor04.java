import java.util.Scanner;

public class exefor04 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Testando Divisões:");
        System.out.println("\nDigite a quantidade de repetição:");
        int N=sc.nextInt();

        for (int i=0;i<N;i++) {
            System.out.println("Digite o primeiro número:");
            int n1=sc.nextInt();
            System.out.println("Digite o segundo número:");
            int n2=sc.nextInt();


            if (n2==0) {
                System.out.println("Divisão Impossivel");
            }
            else{
                double r=(double)n1/n2;
                System.out.println("Resultado:"+r);
            }


        }
        sc.close();
    }
}

