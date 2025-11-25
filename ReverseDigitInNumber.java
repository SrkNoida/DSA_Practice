package org.example.DSA;

import java.util.Scanner;

public class ReverseDigitInNumber {

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input number : ");
        int n = sc.nextInt();

        int ans = 0;
        while(n>0){
            ans = ans*10+n%10;
            n/=10;
        }
        System.out.print("Reversed number is : " +ans);
    }
}
