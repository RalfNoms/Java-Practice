package practice;

import java.util.Scanner;

public class pract1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int userInput;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("What is your age?");
		userInput = scan.nextInt();
		
		System.out.println("Your Age is " + userInput);
		
		
		if(userInput == 25) {
			System.out.println("You're Adult!");
		}else if(userInput < 25) {
			System.out.println("You're younger!");
		}else {
			System.out.println("Out of Bound!");
		}
	
	}
		
	}
	

		


