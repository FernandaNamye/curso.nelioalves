import java.util.Scanner;

public class execond01 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Números negativos e Positivos:");
        System.out.println("\nQual o número que quer conferir?");

        int n=sc.nextInt();

        if(n>0){
            System.out.println("O número é positivo!");
        }
        else{
            System.out.println("O número é negativo!");
        }

        sc.close();


    }
}


