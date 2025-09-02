package com.qa.testng;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test19 {
	
	
	@DataProvider(name="dataset")
	public Object[][]  datamethod(Method m) // object reference of class Method
	{
	if(m.getName().equalsIgnoreCase("method1"))
	{
		Object[][] x= new Object[][] {
			            {10,20,30}};
	
			            return x;
		}
	else if(m.getName().equalsIgnoreCase("method2"))
	{
		Object[][] x= new Object[][] {
			           {"Magnita", " Testing","Hyderabad"}};
			           return x;
		}
	else if (m.getName().equalsIgnoreCase("method3"))
			{
		Object[][] x= new Object[][] {
			                {100,200,300}};
			                return x;
		}
		
	else {
		Object[][] x=new Object[][] {
			            {5,10,15}};
			            return x;
			            
			           		
		}
		
	}				
		
	
	@Test(priority=1,dataProvider="dataset")
	public void method1(int x, int y, int z)
	{
		int w=x+y+z;
		System.out.println(w);
	}
	
@Test(priority=2,dataProvider="dataset")
public void method2( String x, String y, String z)
{
	String w =x+" " +y+" "+z;
	System.out.println(w);
}
@Test(priority=3,dataProvider="dataset")
public void method3(int x, int y, int z)
{
	int w= x+y+z;
	System.out.println(w);
}
}
