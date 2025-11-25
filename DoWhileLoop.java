package org.example.DSA;

import java.util.Scanner;

public class DoWhileLoop {

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of num : ");
        int num = sc.nextInt();

        int n = 10;
        do{
            System.out.println(num);
            num++;
        }while(num<=n);
    }
}
