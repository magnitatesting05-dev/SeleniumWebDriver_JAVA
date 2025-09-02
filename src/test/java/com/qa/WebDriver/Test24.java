package com.qa.WebDriver;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test24 {

	public static void main(String[] args) throws Exception {
		
		// 1. Launch the browser
		
		RemoteWebDriver driver=new ChromeDriver();
		
		// 2. Enter the url in the browser
		
		driver.get("https://www.w3schools.com/jsref/met_win_open.asp");
		
		// 3. wait for 5 sec
		
		Thread.sleep(5000);
		
		// 4. click on try it yourself
		
		driver.findElement(By.linkText("Try it Yourself »")).click();
		
		Thread.sleep(5000);
		
		// 5. to get the window handles ids  of the active browser / tab
		 Set<String> x= driver.getWindowHandles();
		 
		 System.out.println(x);
				
				
		
		

	}

}
