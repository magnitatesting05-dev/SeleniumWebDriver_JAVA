package com.qa.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test48 {

	public static void main(String[] args) throws Exception {
		//1. Launch the browser
		RemoteWebDriver driver =new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3.Enter the url
		driver.get("https://www.facebook.com");
		
		//4. wait for 10 sec
		Thread.sleep(10000);
		
		//5. create new window/Tab
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		//6. Get the ID'S of the Tabs/Windows
		Set <String> s = driver.getWindowHandles();
		System.out.println("set of values" +s);
		Thread.sleep(5000);
		
		//7. change from set <String> to List < String>
		List<String> l = new ArrayList<String>(s);
		System.out.println("list of values" +l);
		
		//8. go to  second Tab and enter the url : www.gmail.com
		driver.switchTo().window(l.get(1));// gmail window index is 1
		//9.enter the url 
		driver.get("https://www.gmail.com");
		//9. Switch from Second window  to First window
		driver.switchTo().window(l.get(0)); // facebook window index is 0
		Thread.sleep(5000);
		
		// 10. Switch from first window  to second window
		
			driver.switchTo().window(l.get(1));
			Thread.sleep(5000);
			
			//11.Switch from second window  to first  window
			
			driver.switchTo().window(l.get(0));
			Thread.sleep(5000);
			
				
				
		
		
		
		
		
		
		
		

	}

}
