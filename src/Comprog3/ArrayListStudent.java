package Comprog3;

import java.util.Scanner;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
public class ArrayListStudent {

	
		class student{
			int ID; //0
			String fname; // 1
			String lname; //2
			String course; //3
			int age; //4
				
		     }
		
          
		
	public static void main(String[] args) {
		int choice;
		Scanner in = new Scanner(System.in);
		Scanner in2 = new Scanner(System.in);
		//Student student = new Student();
		ArrayList<Student> studentList = new ArrayList<Student>();
		
		do {
		System.out.println("Menu");
		System.out.println("1.Add New student Record");
		System.out.println("2.View one Student Record");
		System.out.println("3.View All Student Records in Ascending Order By ID");
		System.out.println("4.View All Student Records in Ascending Order By Name");
		System.out.println("5.Delete one student record");
		System.out.println("6.Exit Program");
		System.out.println("Enter choice:");
		choice= in.nextInt();
		switch(choice)
		{
		case 1: //adding student info
			int choice1 = 1;
			System.out.println("adding a new student record");
	
			    int ID = in.nextInt();
			    String fname = in2.nextLine();
			    String lname = in2.nextLine();
			    String course = in2.nextLine();
			    int age = in.nextInt();
			    
			     System.out.println("Enter ID");
			     System.out.println("Enter First Name");
			     System.out.println("Enter Last Name");
			     System.out.println("Enter course");
			     System.out.println("Enter age");
			  
			     System.out.println("Enter ID");
			     System.out.println("Enter First Name");
			     System.out.println("Enter Last Name");
			     System.out.println("Enter course");
			     System.out.println("Enter age");
			    
			     System.out.println("Enter ID");
			     System.out.println("Enter First Name");
			     System.out.println("Enter Last Name");
			     System.out.println("Enter course");
			     System.out.println("Enter age");
			     
			     
			     
			     studentList.add(new Student(ID, fname, lname, course, age));
			     studentList.add(new Student(ID, fname, lname, course, age));
			     studentList.add(new Student(ID, fname, lname, course, age));
			     
			     for(Student student : studentList) {
						System.out.println("new student record succesfully added.....");
						System.out.println(student.toString());
			     
			     break;
		case 2:
			for(Student student : studentList) {
				System.out.println("new student record succesfully added.....");
				System.out.println(student.toString());
			
			}
			 break;   
		case 3: //view one student info
			int choice2 = 2;
			System.out.println("Enter Student ID to view....");
			System.out.println(studentList.get(0));
			int a = in.nextInt();
			//for(int i=0;i<a; i++){ 
				System.out.println("Display one student record.....");
				System.out.println("Student ID:");
				int ID3 = in.nextInt();
				System.out.println("first name: ");
				String fname3 = in.nextLine();
				System.out.println("last name: ");
				String lname3 = in.nextLine();
				System.out.println("course: ");
				String course3 = in.nextLine();
				System.out.println("age: ");
				int age3 = in.nextInt();
			
				Object[]StudentList = new StudentList[5];
		
			break;
			
		
		case 4: //display values
			for(Student student : studentList) {
				System.out.println(student.toString());
			}
			
			break;
				
	
		case 5:// View all student ID
			int choice3 = 3;
			//System.out.println(StudentList.ID();
			for(Student Student : studentList) {
				System.out.println("Size = " + studentList.size()); 
			}
			
			
		}
		
		}
	 while(choice!=0);
		
	

	
		}
		
			
	}		
		
		//ArrayList<Student> studentList2 = new ArrayList<Student>();
		
		//System.out.println(" adding a new student record");
		
		//int ID = in.nextInt();
		//String fname = in.next();
		//String lname = in.next();
		//String course = in.next();
		//int age = in.nextInt();
		
		
		//studentList.add(new Student(ID, fname, lname, course, age));
		
		
		//for(Student student : studentList) {
		//	System.out.println(student.toString());
		//}
		
		//}
		
		
	//}
		
		
		

	


