package com.qa.dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test4 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.amazon.in");

		//4. wait statement
		Thread.sleep(20000);

		//5.Get all the options from drop dpwn and print them
		WebElement e=driver.findElement(By.xpath("//select [@id='searchDropdownBox']")); // located the drop down
		Select s= new Select(e);  // create a obj to Select class and by passing the dropdown element as argument
		   List<WebElement> l= s.getOptions();  // get all the items in a dropdown and store it in a object 1.
		   
		    for(WebElement k:l)   // print all the items one by one in a drop down
		   {
			   String text=k.getText();
			   System.out.println(text);
			    
			      
		   }
	}
}
		    
		   
		   		  
	









