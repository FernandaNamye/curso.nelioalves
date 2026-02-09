import java.util.Scanner;

public class exewhile01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("\n «««««««««««««««« Sistema de Login »»»»»»»»»»»»»»»");
            System.out.println("\nUSUÁRIO:");
            String login = sc.nextLine();

            System.out.println("----------------------------------------------");
            System.out.println("\nSENHA:");
            int s = sc.nextInt();

            sc.nextLine();

            if (s == 2025) {
                System.out.println("Acesso Permitido");
                break;
            } else {
                System.out.println("Acesso Negado!");
                System.out.println("Tente Novamente!");



            }

        }
        sc.close();

    }

}

