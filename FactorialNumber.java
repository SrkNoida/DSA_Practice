package org.example.DSA;

import java.util.Scanner;

public class FactorialNumber {

    public static void main(String arg[]){

        // print the first n factorial numbers -

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int fact = 1;
        for(int i = 1; i <= n; i++){
            fact = fact*i;
        }
        System.out.print("Factorial is : "+fact);
    }
}
