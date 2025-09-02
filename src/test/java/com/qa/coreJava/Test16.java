package com.qa.coreJava;

public class Test16 {

	// No args Constructor method
	public Test16()
	{
		System.out.println("No args Constructor methods");
	}
	//argumesnts/parameters constructor methods
	public Test16(int a)
	{
		System.out.println("Test16 with one argument Constructor method  with value : "+a);
	}
	public Test16(int a, int b)
	{
		System.out.println("Test16 with 2 arguments Constructor method with values : " +a + " and " +b);
	} 
	public Test16(int a, String b)
	{
		System.out.println("Test16 with 2 arguments Constructor method with  values : " +a + " and " +b);
	}
	public Test16(String a , int b)
	{

		System.out.println("Test16 with 2 arguments Constructor method with  values : " +a + " and " +b);
	}
	public Test16(int a, float b, String c)
	{
		System.out.println("Test16 with 3 arguments Constructor method with  values : " +a + "," +b + " and " +c);
	}
}








