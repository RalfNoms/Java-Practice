package practice;

import java.util.ArrayList;

public class pract6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> fruits = new ArrayList<>();
		
		fruits.add("apple");
		fruits.add("grapes");
		fruits.add("mangoe");
		
		fruits.set(2, "banana");
		for(int i = 0; i<fruits.size(); i++) {
			System.out.println(fruits.get(i));
		}
	}

}
