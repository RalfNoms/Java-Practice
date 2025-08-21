package Comprog3;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class exercise1 {

	
	
	public static void main(String[] args) {
		
		ArrayList<Integer> alist = new ArrayList<Integer>();	
		
		alist.add(9);
		alist.add(10);
		alist.add(5);
		alist.add(6);
		
		System.out.println("default order:" +alist);
		
		Collections.sort(alist);
		
		System.out.println("Ascending Order: " +alist);
	}

}
