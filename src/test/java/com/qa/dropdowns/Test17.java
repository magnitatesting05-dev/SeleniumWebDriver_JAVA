package com.qa.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test17 {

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
		WebElement e=driver.findElement(By.xpath("(// div[text()='Gender'])[2]/following::div[5]"));
		Thread.sleep(3000);

		//5.2 Click on the drop down
		e.click();
		Thread.sleep(3000);

		//5.3 select the item from the dropdown
		for(int i =1; i<=6; i++)
		{
			e.findElement(By.xpath("child :: div[2]/div["+i+"]")).click();
			Thread.sleep(3000);
			e.click(); // To select the item once again 
			Thread.sleep(3000);
		}
	}
}

		






