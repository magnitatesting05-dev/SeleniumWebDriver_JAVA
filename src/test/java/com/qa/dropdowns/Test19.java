package com.qa.dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test19 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the chrome Browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in browser window
		driver.get("https://semantic-ui.com/modules/dropdown.html");

		//4. Wait statment
		Thread.sleep(10000);

		// 5. locate the dropdown and developed by div tag  by developers.
		//5.1 Locate the drop down
		
		WebElement e=driver.findElement(By.xpath("//a[@id='multiple-selection']/following-sibling::div"));
		
		
		//5.2 Click on the drop down to open it.
		e.click();
		Thread.sleep(5000);

		//5.3 select all the item  from the dropdowm
		List<WebElement>items=e.findElements(By.xpath("child::div[2]/div"));
		
		
		//5.4 select one by one item from the drop down
		for( WebElement k : items)
		{
			k.click();
			Thread.sleep(3000);
		}
		Thread.sleep(10000);
		//5.5 Deslect one by one items from the drop down
		    List<WebElement> alreadySelectedItems= e.findElements(By.xpath("child::a"));
		    for(WebElement deselectItem:alreadySelectedItems)
		    {
		    	deselectItem.findElement(By.xpath("child::i")).click();
		    	Thread.sleep(3000);
		    }
	}
}
	
		
		



		






