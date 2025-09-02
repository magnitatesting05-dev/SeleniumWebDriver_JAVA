package com.qa.WebDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test26 {

	public static void main(String[] args) throws Exception {
		
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. Enter the url in the browser
		driver.get("https://www.facebook.com");
         
		// 3. wait for 5 sec
		Thread.sleep(5000);
		
		//Step 4: launch new tab 
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(5000);
		
		//Step 5: goto new tab and enter URL by using getWindowHandles()
		Set<String> x=driver.getWindowHandles();
		
		//set convert into list
		List<String> l=new ArrayList<String>(x);
		driver.switchTo().window(l.get(1));// switch to second tab
		Thread.sleep(5000);
		
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		driver.quit();
		
			
	}

}
