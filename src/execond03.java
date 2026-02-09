import java.util.Scanner;

public class execond03 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Multiplicando números:");
        System.out.println("\nDigite o primeiro número:");
        int A= sc.nextInt();
        System.out.println("\nDigite o segundo número:");
        int B= sc.nextInt();

        if(A%B==0||B%A==0){
            System.out.println("Os números são múltiplos ");
        }
        else{
            System.out.println("Não são Múltiplos!");
        }
        sc.close();

    }
}

