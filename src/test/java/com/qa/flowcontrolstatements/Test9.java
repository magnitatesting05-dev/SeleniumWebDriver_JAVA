package com.qa.flowcontrolstatements;

public class Test9 {

	public void classBasedOnMarksByUsingSwitchCase(int totalMarks)
	{
		
		int key;
		if (totalMarks>=360)
		{
			key=1;
			
		}
		
		else if (totalMarks <360 && totalMarks>=260)
		{
			key=2;
			
		}
		else if (totalMarks<260 && totalMarks>=200)
		{
			key=3;
		}
		else
	{
		key=4;
	}
		switch(key)
		{
		case 1: System.out.println("First class");
		break;
		case 2:System.out.println("second class");
		break;
		case 3: System.out.println("Third class");
		break;
		case 4: System.out.println("Fail");
		break;
		default: System.out.println("Invalid Marks");
		}
	}
	}


