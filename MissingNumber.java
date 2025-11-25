package org.example.DSA;

public class MissingNumber {

    public static void main(String arg[]){

        int[] nums = {1,2,4,5,6,7};
        int n = 7;

        int missingNumber = missingNum(nums, n);
        System.out.println(missingNumber);
    }

    public static int missingNum(int[] nums, int n){
        int expectedNum = n*(n+1)/2;

        int actualNum = 0;
        for(int num: nums){
            actualNum += num;
        }
        return expectedNum-actualNum;
    }
}
