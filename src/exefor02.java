import java.util.Scanner;

public class exefor02 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("DIGITE UM NÚMERO:");
        int N=sc.nextInt();
        int in=0;
        int out=0;


        for (int i=1;i<=N;i++) {
            int x=sc.nextInt();
            if(x>=10 && x<=20){
                in++;
            }
            else{
                out++;
            }



        }
        sc.close();
        System.out.println(+in+ "in");
        System.out.println(+out+ "out");

    }
}

