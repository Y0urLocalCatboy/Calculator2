package org.example;

public class CalculatorLauncher {

    public static void main(String[] args) {
        System.out.println("Coming soon!");
    }
    public static int addition(int a, int b) {
        return a + b;
    }
    public static int subtraction(int a, int b) {
        return a - b;
    }
    public static int multiplication(int a, int b) {
        return a * b;
    }
    public static float division(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return (float) a / b;
    }
}
