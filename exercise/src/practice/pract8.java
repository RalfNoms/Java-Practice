package practice;

import java.util.Scanner;

public class pract8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[][] seats = {
			        {0, 0, 0, 1, 1, 1, 0, 0, 1, 1},
			        {1, 1, 0, 1, 0, 1, 1, 0, 0, 0},
			        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
			        {0, 0, 0, 1, 1, 1, 1, 0, 0, 0},
			        {0, 1, 1, 1, 0, 0, 0, 1, 1, 1}
			        };
			        Scanner sc = new Scanner(System.in);
			        //your code goes here
			        System.out.println("Enter row");
			        int row = sc.nextInt();
			        System.out.println("Enter col");
			        int col = sc.nextInt();

			        if(seats[row][col] == 0){
			            System.out.println("Free");
			        }else {
			            System.out.println("Sold");
			        }

	}

}
