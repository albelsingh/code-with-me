package org.java.java17feature;

public class PatternMatching {
    public static void main(String[] args) {
        Object obj = "Hello, Java 17!";

        //Before java 17
        if (obj instanceof String) {
            String s = (String) obj;
            System.out.println("The length of the string before 17 is: " + s.length());
        }

        // Pattern Matching for instanceof
        if (obj instanceof String str) {
            System.out.println("The length of the string is: " + str.length());
        }
    }
}
