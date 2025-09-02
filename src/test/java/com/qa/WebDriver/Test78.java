package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test78 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_input_attributes_value");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5. Switch into frame
		  driver.switchTo().frame("iframeResult");
		  
		  //6. get the total element count in findElements() method
	List<WebElement> l= driver.findElements(By.xpath("//*"));
	System.out.println(l.size());
	}
}

// collect all elements in given frame
		  
		 
  