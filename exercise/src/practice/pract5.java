package practice;

import java.util.Scanner;

public class pract5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String[] menu = {"Tea", "Espresso", "Americano", "Water", "Hot Chocolate"};
	        Scanner sc = new Scanner(System.in);
	        int choice = sc.nextInt();
	        
	        if(sc.hasNextInt()) {
	        	//int choice = sc.nextInt();
	        	
	        	if(choice >= 0 && choice <= menu.length) {
	        		String selectedDrink = menu[choice];
	        		System.out.println(selectedDrink);
	        	}else {
	        		System.out.println("invalid");
	        	}
	        }else {
	        	System.out.println("invalid input; please try again");
	        }
	        sc.close();
	        

	}

}
