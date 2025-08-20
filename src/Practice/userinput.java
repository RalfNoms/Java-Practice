package Practice;

import java.util.Scanner;

public class userinput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.print("What is your name?:");
		String name = scan.next();
		System.out.print("What is your age?:");
		int age = scan.nextInt();
		
		System.out.println("Hello " + name + "!");
		System.out.println("your are " + age + " years old!");

	}

}
