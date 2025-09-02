package com.qa.dropdowns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;

public class Test3 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.amazon.in");

		//4. wait statement
		FluentWait<RemoteWebDriver> wait = new FluentWait<RemoteWebDriver> (driver);
		wait.withTimeout(Duration.ofSeconds(60)); // maximum waiting time
		wait.pollingEvery(Duration.ofSeconds(1));  // Interval time to check the condition
		WebElement   e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select [@id='searchDropdownBox']")));
			
		//5.Verify whether the dropdown is single select or multiple select by using isMultiple() method
		Select s= new Select(e);
		boolean x= s.isMultiple();
		//6 Verify the dropdown is single select or multiple select
		if (x==true)
		{
			System.out.println("DropDown is Multiselect");
		}
		else
		{
			System.out.println("DropDown is Singleselect");

		}
	}
}








