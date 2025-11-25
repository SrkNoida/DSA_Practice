package org.example.DSA;

public class ReverseString {

    public static void main(String arg[]){

        String str = "Hello world";
        String revString = "";

        for (int i = str.length() - 1; i >= 0; --i) {
            revString += str.charAt(i);
        }

        System.out.println(revString);
    }
}
