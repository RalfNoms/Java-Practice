
package advance.database.management;

import java.util.Scanner;

public class Test4 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user how many times they want to input numbers (for now we use two inputs as per the example)
        System.out.print("Enter the number of times you want to input numbers: ");
        int numInputs = scanner.nextInt();
        
        // Declare an array to store the inputs
        int[] numbers = new int[numInputs];
        
        // Prompt the user to input the numbers
        System.out.println("Please enter numbers:");
        for (int i = 0; i < numInputs; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Prompt the user to select an operation
        System.out.println("Please select an operation:");
        System.out.println("[1] Addition\n[2] Subtraction\n[3] Multiplication\n[4] Division\n[5] Modulo");
        int operation = scanner.nextInt();
        
        // Perform the operation based on user choice
        int result = 0;
        switch (operation) {
            case 1:
                System.out.println("You chose addition!");
                result = numbers[0] + numbers[1];
                System.out.println(numbers[0] + " + " + numbers[1] + " = " + result);
                break;
            case 2:
                System.out.println("You chose subtraction!");
                result = numbers[0] - numbers[1];
                System.out.println(numbers[0] + " - " + numbers[1] + " = " + result);
                break;
            case 3:
                System.out.println("You chose multiplication!");
                result = numbers[0] * numbers[1];
                System.out.println(numbers[0] + " * " + numbers[1] + " = " + result);
                break;
            case 4:
                System.out.println("You chose division!");
                if (numbers[1] != 0) {
                    double divisionResult = (double) numbers[0] / numbers[1];
                    System.out.println(numbers[0] + " / " + numbers[1] + " = " + divisionResult);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            case 5:
                System.out.println("You chose modulo!");
                if (numbers[1] != 0) {
                    result = numbers[0] % numbers[1];
                    System.out.println(numbers[0] + " % " + numbers[1] + " = " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operation selected.");
                break;
        }

        // Close the scanner
        scanner.close();
    }
}

        
        
    