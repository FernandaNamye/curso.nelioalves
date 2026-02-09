import java.util.Scanner;

public class sec06 {
        public static void main(String[]args){

            Scanner sc=new Scanner(System.in);

            int x=sc.nextInt();
            int s=0;

            while(x!=0){
                s+=x;
                x=sc.nextInt();
            }
            System.out.println(s);
            sc.close();
        }
    }

