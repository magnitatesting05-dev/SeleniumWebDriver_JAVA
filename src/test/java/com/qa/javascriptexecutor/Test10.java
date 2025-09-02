package com.qa.javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test10 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://stackoverflow.com/questions/38653910/actions-click-script-selenium");

		//4. Wait statement.
		Thread.sleep(60000);

		
		//6. Element move from top to bottom
		WebElement e=driver.findElement(By.xpath("(//pre[contains(@class,'lang-java')])[1]"));

		//7. Create an obj to Actions class
		Actions act=new Actions(driver);
		act.sendKeys(e,Keys.END).build().perform();
		act.pause(Duration.ofSeconds(10)).build().perform();
		act.sendKeys(e,Keys.HOME).build().perform();
	}
}
































