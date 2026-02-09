import java.util.Scanner;

public class exewhile03 {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        int Alcool=0;
        int Gasolina=0;
        int Diesel=0;
        int c=sc.nextInt();

        while (c>0){
            System.out.print("\n «««««««««««« POSTO DE GASOLINA »»»»»»»»»»»»»»»»»»»»");
            System.out.println("\n Digite o código por favor:");


            switch (c) {

                case 1:
                    Alcool++;
                    break;
                case 2:
                    Gasolina++;
                    break;
                case 3:
                    Diesel++;
                    break;
                case 4:
                    System.out.println("Muito Obrigado!");
                    System.out.println("Alcool:" + Alcool);
                    System.out.println("Gasolina:" + Gasolina);
                    System.out.println("Diesel:" + Diesel);
                    continue;

                default:
                    System.out.println("Valor inválido,tente novamente...");


            }


        }


    }



}


