package org.example.DSA;

import java.util.Scanner;

public class CountNumberOfDigit {

    public static void main(String arg[]){

        // Count the number of digit for a given number -

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Input of number : ");
        int n = sc.nextInt();

        int numberOfDigit = 0;
        while(n>0) {
            n = n / 10;
            numberOfDigit++;
        }
        System.out.println("Number of digit is : "+numberOfDigit);
    }
}
