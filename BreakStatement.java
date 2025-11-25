package org.example.DSA;

import java.util.Scanner;

//  find first number which is multiply by 7 and 5 both -
public class BreakStatement {

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number is : ");
        int n = sc.nextInt();

        while(true){
            if((n%7 == 0) && (n%5 == 0)){
                System.out.println("Found number is : "+n);
                break;
            }
            n++;
        }
    }
}
