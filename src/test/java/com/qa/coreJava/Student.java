package com.qa.coreJava;

public class Student {
//properties of Student class
	public int rollno;
	public String name;
	public static String college="Narayana"; //class variables shared by all isntances
	
	public Student(int x, String y)
	{
		rollno=x;
		name=y;
	}
	public void display() 
	{
		System.out.println(rollno+ " " + name + " " +college);
		
	}
}
		
		
	

