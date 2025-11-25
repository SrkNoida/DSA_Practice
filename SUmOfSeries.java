package org.example.DSA;

import java.util.Scanner;

public class SUmOfSeries {

    public static void main(String arg[]){

        //find the sum of following series>>> s = 1-2+3-4+5...n

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n is : ");
        int n = sc.nextInt();

        int ans = 0;
        for(int i=0; i<=n; i++){
            if(i%2==0){
                ans-=i;
            }else{
                ans+=i;
            }
        }
        System.out.println("Sum of series is : "+ans);
    }
}
