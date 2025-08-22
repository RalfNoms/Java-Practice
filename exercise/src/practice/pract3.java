package practice;

import java.util.Scanner;

public class pract3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Age");
		int age = scan.nextInt();
		
		if(age >= 0 && age <= 11 ){
			System.out.println("Child");
		}else if(age >= 12 && age <= 17){
			System.out.println("Teen");
		}else if(age >= 18 && age <= 64){
			System.out.println("Adult");
			
		}

	}

}
