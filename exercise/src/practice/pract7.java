package practice;

import java.util.Scanner;

public class pract7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		 double[] revenue = {88750, 125430, 99700, 14500, 158000, 65000, 99000, 189000, 210000, 42000, 165800, 258900};
	        //your code goes here
	        double sum = 0.0;
	        for(int x = 0; x<revenue.length; x++){
	            sum += revenue[x];
	        }
	        double avg = sum / revenue.length;
	       System.out.println(avg);
		
	     
	}

}
