package org.example.DSA;

import java.util.Scanner;

public class UserInput {

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Emp Id...");
        int num = sc.nextInt();
        sc.nextLine();
        System.out.println("Your Emp Id is : "+num);

        System.out.println("Enter your name...");
        String str = sc.nextLine();
        System.out.println("your name is : "+str);


    }
}
