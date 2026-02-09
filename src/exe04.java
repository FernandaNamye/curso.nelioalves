import java.util.Locale;
import java.util.Scanner;

public class exe04 {
    public static void main(String[]args){
        Locale.setDefault(Locale.US);
        Scanner sc=new Scanner(System.in);

        while (true) {
            System.out.println("\n===========================================");
            System.out.println("--- Registro de Salário ---");
            System.out.println("===========================================");
            System.out.print("Nome do funcionário (ou 'fim' para sair): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("fim")) {
                break;
            }

            System.out.println("\n===========================================");
            System.out.print("Valor que recebe por hora:");
            float H1=sc.nextFloat();
            System.out.println("\n===========================================");
            System.out.print("Horas trabalhadas:");
            float H2=sc.nextFloat();
            float r=H1*H2;
            System.out.println("\n«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");
            System.out.print("Salário que o funcionário irá receber:\n");
            System.out.println("\n«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»«»");
            System.out.printf("%s recebe %.2f por hora e teve %.2f de horas trabalhadas\n",name, H1,H2);
            System.out.printf("O salário que irá receber é de:%.2f\n",r);



        }
        System.out.println("Sistema encerrado.");
        sc.close();

    }
}


