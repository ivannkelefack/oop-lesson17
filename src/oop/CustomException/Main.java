package oop.CustomException;

public class Main {
    public static void main(String[] args) {
        int value = -5;

        try {
            if (value < 0) {
                throw new NegativeValueException("Value cannot be negative: " + value);
            }
            System.out.println("Value is valid: " + value);
        } catch (NegativeValueException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}

