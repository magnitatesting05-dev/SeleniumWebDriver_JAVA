package com.qa.testng;

import java.lang.reflect.Method;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test20 {
	@DataProvider(name="dataset")
	public Object[][] datamethod(ITestContext tc)
	{
	String[]groupNames=tc.getIncludedGroups();
	for(String group:groupNames)
	{
		if(group.equalsIgnoreCase("ArithmetricOperations"))
		{
			Object[][] x=new Object[][] {
				           {20,30,40}};
				           return x;
		}
				           
		else if (group.equalsIgnoreCase("StringManipulations"))
				{
			Object[][] x= new Object[][] {
				{"Magnitia", "Testing","Hyderabad"}};
				return x;
			}
		else
		{
			Object[][] x= new Object[][] {
				              {10,50,60}};
				              return x;
			}
			
 		}			
	
	return null;
		
	}						
	
	@Test(priority=1,dataProvider="dataset", groups= {"ArithmetricOperations"})
	public void method1(int x, int y, int z)
	{
		int w=x+y+z;
		System.out.println(w);
	}
	
@Test(priority=2,dataProvider="dataset",groups= {"StringManipulations"})
public void method2( String x, String y, String z)
{
	String w =x+" " +y+" "+z;
	System.out.println(w);
}
@Test(priority=3,dataProvider="dataset",groups= {"ArithmetricOperations"})
public void method3(int x, int y, int z)
{
	int w= x+y+z;
	System.out.println(w);
}
}
