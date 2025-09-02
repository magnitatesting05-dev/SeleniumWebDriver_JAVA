package com.qa.dropdowns;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test14 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.amazon.in");

		//4. wait statement
		Thread.sleep(25000);

		// 5.get all options from dropdown and print them
		
		WebElement 	e=driver.findElement(By.xpath("//select[@id='searchDropdownBox']")); // locate the drop down elemnet
		Select s=new Select(e); // create a obj of Select class and pass on drop down elemnent as an arguments
		
		//6. verify the list of all items are in sorted order or not and create 2 array list 
	  List<String> l1=new ArrayList<String>();
	  List<String> l2=new ArrayList<String>();
	   List<WebElement> k= s.getOptions();
	   for (int i =1; i<k.size();i++)
	   {
		   l1.add(k.get(i).getText());
		   l2.add(k.get(i).getText());
	   }
	   Thread.sleep(5000);
	  // sort the array list 1
	   Collections.sort(l1);  // sort the array list 1
	   System.out.println("After sorted array list1 : " +l1.toString());
	   System.out.println("Array list 2  : "+l2.toString());
	   Thread.sleep(5000);
	   
	   if(l1.equals(l2)) // compare 2 arrays
	   {
		   System.out.println("Items in the drop down are in sorted");
	   }
	   else
	   {
		   System.out.println("Items in the drop down are not in sorted");
		  
	   }
	}
}
		   
	 
		  
	   
		   
		   
		   
		   
		   
		   
		   
	  
	   
	  
		


	































