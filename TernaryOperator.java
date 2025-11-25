package org.example.DSA;

import java.util.Scanner;

public class TernaryOperator {

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int num = sc.nextInt();

        String ans;
        ans = (num%2 == 0)? "Even Number":"Odd Number";
        System.out.println(ans);

        // Check conditions -
        // print the value if number is even and divisible by 3 -

        System.out.print("Enter the value: ");
        int value = sc.nextInt();

        if(value%2 == 0 && value%3 == 0){
            System.out.println(value);
        }
    }
}
