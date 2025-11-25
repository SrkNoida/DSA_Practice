package org.example.DSA;

import java.util.Scanner;

public class EvenOddNumberCheck {

    // To check given number n is Even or Odd. return True for Even or false for Odd -
    /*public static boolean isEven(int n){
        return n%2 == 0;
    }
    public static void main(String arg[]){
        int number = 70;
        boolean result = isEven(number);
        System.out.println("Is the number Even: " +result);
    }*/

    // To check given number is Even or Odd -

    public static boolean isEven(int n){
        return n%2 == 0;
    }
    public static void main(String arg[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();

        if(isEven(number)){
            System.out.println("Number is Even: " +number);
        }else{
            System.out.println("Number is odd: " +number);
        }
        scanner.close();
    }
}
