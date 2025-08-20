package Practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Runner {

	public static void main(String[] args) {
		
		
		List<Laptop> laps = new ArrayList<>();
		laps.add(new Laptop("Dell", 16, 800));
		laps.add(new Laptop("Apple", 8, 700));
		laps.add(new Laptop("Ace", 12, 1200));
		
		Collections.sort(laps);
		
		
		for(Laptop l: laps) {
			System.out.println(l);
		}
			
		
		

	}

}
