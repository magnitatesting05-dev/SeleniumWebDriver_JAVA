package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test9 {

	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://jqueryui.com/slider/#slider-vertical");

		//4. wait statment
		Thread.sleep(10000);

		//5. switch to frame
		driver.switchTo().frame(0);

		//6. move bubble from Top to bottom (x is 0 and y is +ve : vertical slider)
		  WebElement e= driver.findElement(By.xpath("//div[@id='slider-vertical']/span"));
		  Actions act = new Actions(driver); // create an object to Actions class
		  act.dragAndDropBy(e, 0, 100).build().perform(); // drag and drop   the bubble to top to bottom by 90 pixles
		  Thread.sleep(10000);
		  
		  //7. move the bubble from bottom to Top ( x is 0, y is -ve)
		   act.dragAndDropBy(e, 0, -100).build().perform(); // drag and drop from bottom to top by 100 pixels
	}
}









