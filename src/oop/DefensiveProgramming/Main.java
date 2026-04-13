package oop.DefensiveProgramming;

public class Main {
    public static void main(String[] args) {

        double numerator = 10;
        double denominator = 0;

        try {
            if (denominator == 0) {
                throw new IllegalArgumentException("Denominator cannot be zero.");
            }
            System.out.println("Result: " + (numerator / denominator));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        String text = "Hello";
        int index = 9;

        try {
            if (text == null) {
                throw new IllegalArgumentException("Text cannot be null.");
            }
            if (index < 0 || index >= text.length()) {
                throw new IllegalArgumentException(
                        "Index " + index + " is out of bounds for string of length " + text.length()
                );
            }
            System.out.println("Char at " + index + ": " + text.charAt(index));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}