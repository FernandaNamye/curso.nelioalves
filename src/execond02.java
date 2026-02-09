import java.util.Scanner;

public class execond02 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("PAR OU IMPAR?");
        System.out.println("\nDigite um número por favor:");
        int n=sc.nextInt();

        if(n%2==0){
            System.out.println("O número é PAR!!");
        }
        else{
            System.out.println("O número é Impar!!");
        }
        sc.close();


    }
}


