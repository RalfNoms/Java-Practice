package practice;

import java.util.ArrayList;
import java.util.Scanner;

public class pract4 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int rows;
		int columns;
		String symbols = "";
		
		System.out.println("Enter # how many rows");
		rows = scan.nextInt();
		System.out.println("Enter # how many columns");
		columns =  scan.nextInt();
		System.out.println("Enter symbols to use");
		symbols = scan.next();
		
		for(int i = 1; i<=rows; i++) {
			System.out.println();
			for(int j = 1; j<=columns; j++) {
				System.out.print(symbols);
				
			}
		}
		
		
	}

}
