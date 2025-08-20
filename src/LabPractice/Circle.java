package LabPractice;

import java.util.Scanner;

public abstract class Circle implements Shape {
	
	double x, y, radius , area;
	
public Circle (double x, double y, double radius, double area) {	
	this.x = x;
	this.y = y;
	this.radius = radius;
	this.area = area;
}
public double getarea() {
	return area = Math.PI * radius * radius;
}
public double getradius() {
	return radius;
}	
public boolean contains(double x, double y, double radius) {
	return this.contains(x, y, radius);
	
}
public double getX() {
	return x;
}
public void setX(double x) {
	this.x = x;
}
public double getY() {
	return y;
}
public void setY(double y) {
	this.y = y;
}
public String toString() {
	return "The area of this Circle is:" + area;	
}

}


