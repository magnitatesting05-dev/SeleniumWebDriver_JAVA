package com.qa.WebDriver;

public class Test11_Test12_Runner {

	public static void main(String[] args) {
	

	//way1:create a object by using Test12 class
				
				Test12 obj=new Test12();
				obj.method1();
				obj.method2("Ratan" , "Tata");
				
				//way2 :Create a object in Test11 by using concrete class constructor method test12
				
				Test11 obj1= new Test12();
				obj1.method1();
				obj1.method2 ("Abdul" , "Kalam");

			}
		


	}


