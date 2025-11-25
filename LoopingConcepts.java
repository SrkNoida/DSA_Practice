package org.example.DSA;

import java.util.Scanner;

public class LoopingConcepts {

    public static void main(String arg[]){

        // print n natural numbers -

      /*  Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();

        int num = 1;
        while(num <= n){
            System.out.println("Value of Num : "+num);
            num++;
        }*/

        // Print sum of n natural numbers -
        Scanner sc = new Scanner(System.in);
        System.out.print("ENter the value of n : ");
        int n = sc.nextInt();

        int num = 1;
        int sum = 0;

        while(num <= n){
            sum = sum+num;
            System.out.println("Sum is : "+sum);

            num++;
        }
    }
}
