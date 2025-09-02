package com.qa.flowcontrolstatements;

public class Test12 {
	public void operationOnTwoNumbers(String operator, int x, int y)
	{
		int z;
		switch(operator)
		{
		case"+" :  z=x+y;
		System.out.println("Addition is: " +z);
		break;
		
		case "-" : z = x-y;
		System.out.println("Subtraction is: " +z);
		break;
		
		case "*" : z=x*y;
		System.out.println("Multiplication  is: " +z);
		break;
		
		case "/" : z=x/y;
		System.out.println("Division is: " +z);
		break;
		
		case "%" : z=x%y;
		System.out.println("Modulus is: " +z);
		break;
		
		default: System.out.println("Invalid Opearator") ;
		}
	}
}
		
		
		
		
		
		
	


