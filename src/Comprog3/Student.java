package Comprog3;

import java.util.Scanner;
public class Student {

	
	
	
	public Student(int ID, String fname, String lname, String course, int age) {
		super();
		this.ID = ID;
		this.fname = fname;
		this.lname = lname;
		this.course = course;
		this.age = age;
	}
	
	public Student() {
		
		//a.getAge();
		
	}

	int ID;
	String fname;
	String lname;
	String course;
	int age;
	public int getID() {
		return ID; 
	}
	public void setID(int iD) {
		ID = iD;
       Scanner a = new Scanner(System.in);
       int ID;
		//a.ID;
	//System.out.printIn(a.ID);
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getAge() {
		return age;
	}
	
	
	
	@Override
	public String toString() {
		return "Student [ID=" + ID + ", fname=" + fname + ", lname=" + lname + ", course=" + course + ", age=" + age
				+ "]";
	}
	
	
	
	
	
	
	
}
