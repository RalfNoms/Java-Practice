package file;

import java.io.File;
import java.io.IOException;

public class filedemoclass {

	public static void main(String[] args) {
		File myFile = new File("javafile.txt");
		
		try {
			if (myFile.createNewFile()) {
				System.out.println("File created succesfully");
			}else {
				System.out.println("File creation error");
			}
		} catch (IOException e) {
			System.out.println("File error");
			e.printStackTrace();
		}

	}

}
