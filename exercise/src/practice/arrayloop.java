package practice;

import java.util.Scanner;

public class arrayloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Entered how many friends would you choose");
		int length = scan.nextInt();
		
		
		String names [] = new String[length];
		for(int name = 0; name <length; name++) {
			System.out.println("Entered your friend ");
			names [name] = scan.next();
		}
		scan.close();
		
		System.out.println("You're friends are");
		for(int name = 0; name < length; name++) {
			System.out.println(names[name]);
		}
		
		
		
		
		
		
		
		

	}

}
