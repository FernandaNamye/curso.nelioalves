import java.util.Scanner;

public class execond06 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Intervalos de tempo:");

        System.out.println("\n Digite o intervalo:");
        int i= sc.nextInt();

        if(i>=0 && i<=25){
            System.out.println("O intervalo é de (0,25)");

        }
        else if(i>25 && i<=50){
            System.out.println("O intervalo é de (25,50)");
        }

        else if(i>50 && i<=75){
            System.out.println("O intervalo é de (50,75)");
        }
        else if(i>75 && i<=100){
            System.out.println("O intervalo é de (75,100)");

        }
        else{

            System.out.println("INTERVALO INVÁLIDO!");
        }
        sc.close();

    }


}

