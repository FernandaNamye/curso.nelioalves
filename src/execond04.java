import java.util.Scanner;

public class execond04 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Calculando as horas:");
        System.out.println("\nDigite a hora do inicio do jogo por favor:");
        int i= sc.nextInt();
        System.out.println("Digite a hora que se encerrou o jogo por favor:");
        int f=sc.nextInt();

        int d;

        if(f>i){
            d=f-i;

        }
        else{
            d=(24-i)+f;

        }
        System.out.println("O jogo durou "+d+" horas");
        sc.close();

    }
}

