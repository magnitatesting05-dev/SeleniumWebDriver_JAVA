package com.qa.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test2 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");

		//4. wait statement
		Thread.sleep(20000);
		driver.switchTo().frame("iframeResult");
		
		//5. Verify the DropDown is single or multi select by using isMultiple() method
		WebElement  e= driver.findElement(By.xpath("//select[@id='cars']")); // locate the element by using x path
		Select s= new Select(e); //create a object of class 'Select'
		boolean  x=s.isMultiple();
		
		//7. Verify the dropdown is single select or multi select
		if(x==true)
		{
			System.out.println("Dropdown is multiselect");

		}
		else
		{
			System.out.println("Dropdown is single select");
		}
	}
}











