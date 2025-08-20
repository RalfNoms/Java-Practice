package LabPractice;

import java.util.Scanner;

public abstract class Year implements YearSmart {
	
	
public static void main(String[]args) {
	Scanner scan = new Scanner(System.in);
	int year;
	
	System.out.println("Enter a year:");
	year = scan.nextInt();
	scan.close();
	
	if(year % 4 == 0 && year % 100 !=0) {
		System.out.println( year +"is a leap year");
	}else if(year % 400 ==0) {
		System.out.println(year + "is a leap year");
	}else {
		System.out.println( year + "is not a leap year");
	}
}
		
	
	
}
