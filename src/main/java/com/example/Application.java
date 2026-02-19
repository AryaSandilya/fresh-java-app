package com.example;

public class Application {
    public static void main(String[] args) {
        System.out.println("=== Fresh Java Application ===\n");
        
        // Test Greeting class
        Greeting greeting = new Greeting();
        greeting.welcomeUser("Developer");
        
        System.out.println();
        
        // Test Calculator class
        Calculator calc = new Calculator();
        int a = 10;
        int b = 5;
        
        System.out.println("Calculator Results:");
        System.out.println(a + " + " + b + " = " + calc.add(a, b));
        System.out.println(a + " - " + b + " = " + calc.subtract(a, b));
        System.out.println(a + " * " + b + " = " + calc.multiply(a, b));
        System.out.println(a + " / " + b + " = " + calc.divide(a, b));
        //System.out.println("This is My calculator project");
        System.out.println("\n=== Application Completed Successfully ===");
    }
}
