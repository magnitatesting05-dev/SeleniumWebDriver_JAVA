package com.qa.operators;

public class Test17 {

	public static void main(String[] args) {
		
		int a=10;
		int b=10;
		if (a++!=10 & b++!=10) // if both conditions false , it will out of if loop then execute s.o.p
		{
			
		}
			System.out.println("A value is " +a+ "\t"+ "B value is "+b); // output is 11,11
		
       int c=10;
        int d=10;
        
        if(c++!=10 && d++!=10)
        {
        	
        }
        	System.out.println("C value is " +c+ "\t"+ "D value is "+d); // output is 11,10
        
    
	}

}
