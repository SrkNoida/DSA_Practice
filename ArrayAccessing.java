package org.example.DSA;

public class ArrayAccessing {

    public static void main(String arg[]){

       /* Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int arr = sc.nextInt();
*/
        int ages[] = new int[3]; //declared Array

        ages[0] = 34; // assigning values
        ages[1] = 12;
        ages[2] = 45;

        //ages[5] = 22;

       // System.out.println(ages[1]); // Accessing values of array

        //using loop-
        for(int i=0; i<3; i++){
            System.out.println(ages[i]);
        }
        //for-each loop-
        for(int a: ages){
            System.out.println(a);
        }

        // Calculate sum of all elements of Array -
        int arr1[] = {1,5,3};
        int sum = 0;

        for(int i=0; i<arr1.length; i++){
            sum = sum+arr1[i];
        }
        System.out.println("/");
        System.out.println("Sum of all elements of Array is : "+sum);
    }
}
