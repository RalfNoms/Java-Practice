/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package advance.database.management;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Activity3 {
   
    /*
    public static int add(int a, int b) {
        return a + b;
    }

    // Method to subtract two integers
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Method to multiply two integers
    public static int multiply(int a, int b) {
        return a * b;
    }

     public static int division(int a, int b){
         return a / b;
     }    
         
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
            // Input first number
        System.out.println("Enter first number: ");
        int firstNumber = scan.nextInt();

        // Input second number
        System.out.println("Enter second number: ");
        int secondNumber = scan.nextInt();

        // Perform operations
        int sum = add(firstNumber, secondNumber);
        int difference = subtract(firstNumber, secondNumber);
        int product = multiply(firstNumber, secondNumber);
        int quotient = division(firstNumber, secondNumber);

        // Display results
        System.out.println(firstNumber + " + " + secondNumber + " = " + sum);
        System.out.println(firstNumber + " - " + secondNumber + " = " + difference);
        System.out.println(firstNumber + " x " + secondNumber + " = " + product);
        System.out.println(firstNumber + " / " + secondNumber + " = " + quotient);
    }
        
    */
    
    
      public static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Overloaded method to multiply two doubles
    public static double multiply(double a, double b) {
        return a * b;
    }

    
   
    
    public static void main(String []args){
       Scanner scan = new Scanner(System.in);

        // Input for multiplying three integers
        System.out.println("Enter first number : ");
        int firstInt = scan.nextInt();

        System.out.println("Enter second number : ");
        int secondInt = scan.nextInt();

        System.out.println("Enter third number : ");
        int thirdInt = scan.nextInt();

        // Calling the method to multiply three integers
        int productOfThree = multiply(firstInt, secondInt, thirdInt);
        System.out.println("The product of three numbers is: " + productOfThree);

        // Input for multiplying two doubles
        System.out.println("Enter first number : ");
        double firstDouble = scan.nextDouble();

        System.out.println("Enter second number : ");
        double secondDouble = scan.nextDouble();

        // Calling the method to multiply two doubles
        double productOfTwo = multiply(firstDouble, secondDouble);
        System.out.println("The product of two numbers is: " + productOfTwo);

        scan.close(); // Close the scanner to prevent resource leaks
    
    }

    
}
