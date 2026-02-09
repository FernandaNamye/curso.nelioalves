import java.util.Locale;
import java.util.Scanner;

public class execond05 {
    public static void  main(String[]args){
        Locale.setDefault(Locale.US);
        Scanner sc=new Scanner(System.in);

        System.out.println("Digite o código por favor:");
        int c=sc.nextInt();
        System.out.println("Digite a quantidade por favor:");
        int q=sc.nextInt();

        double pu=0;

        switch (c){
            case 1:
                pu=4.00;
                break;
            case 2:
                pu=4.50;
                break;
            case 3:
                pu=5.00;
                break;
            case 4:
                pu=5.50;
                break;
            case 5:
                pu=2.00;
                break;
            case 6:
                pu=1.50;
                break;
            default:
                System.out.println("Código inválido!");
                break;
        }
        if(pu>0){
            double t=pu*q;
            System.out.printf("Total: $ %.2f",t);
        }
        sc.close();

    }
}



