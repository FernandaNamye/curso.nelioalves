import java.util.Locale;
import java.util.Scanner;

public class sec03 {
    public static void main(String[] args){

        Scanner Sc=new Scanner(System.in);
        Locale.setDefault(Locale.US);
        String x;
        int y;
        double z;
        x=Sc.next();
        y=Sc.nextInt();
        z=Sc.nextDouble();

        System.out.println("Dados Digitados:" );
        System.out.println(x);
        System.out.println(y);
        System.out.println((z));

        Sc.close();


    }

}
