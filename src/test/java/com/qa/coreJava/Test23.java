package com.qa.coreJava;

public class Test23 {

	public static void main(String[] args) {   
		int x= Integer.parseInt(args[0]); // convert string to integer
		int y= Integer.parseInt(args[1]); // convert string to integer
		int z= x+y;
		System.out.println("Sum of two numbers : " +z);
		main();          //JRE search for the syntax for main() method
	}
		
		public static void main()
	  {
			System.out.println("main() method overloading");
	  }
}
	

		
		

	


