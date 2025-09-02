package com.qa.flowcontrolstatements;

public class Test6 {

	public static void main(String[] args) {
		int totalMarks=250;
		if (totalMarks>=360)
		{
			System.out.println("First Class");
		}
		
		else if (totalMarks <360 && totalMarks>=260)
		{
			System.out.println("Second Class");
			
		}
		else if (totalMarks<260 && totalMarks>=200)
		{
			System.out.println("Third Class");
		}
		else
	{
		System.out.println("Fail");
	}
	}

}
