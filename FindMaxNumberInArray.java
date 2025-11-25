package org.example.DSA;

public class FindMaxNumberInArray {

    public static void main(String arg[]){

        int arr[] = {3, 5, 8, 2, 10, 7};

        int ans = arr[0];
        for(int i=0; i<arr.length; i++){

            if(arr[i]<ans){
                ans = arr[i];

            }
        }
        System.out.println("Maximum value of Array is : "+ans);

    }
}
