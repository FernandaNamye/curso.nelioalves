import java.util.Scanner;

public class exefor01 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("DIGITE UM NÚMERO:");
        int x=sc.nextInt();

        for (int i=1;i<=x;i++) {
            if (i % 2 !=0){
                System.out.println(i);
            }
        }

    }
}

