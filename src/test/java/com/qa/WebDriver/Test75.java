package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test75 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.gmail.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5. To get the count of all elements by using findElemeents method
		List<WebElement> l= driver.findElements(By.xpath("//*"));
		System.out.println("Total Elements " +l.size());
		 int VisibleElementsCount=0;
		 int HiddenElementsCount=0;
	        
		//6. go to each and every element
		for (WebElement e:l)
		{
			Thread.sleep(2000);
			if(e.isDisplayed())
			{
				VisibleElementsCount++;
				Thread.sleep(2000);
				if(e.getAccessibleName()!= null)
				{
					System.out.println(" Name of the element " +e.getAccessibleName());
					
				}
				else
				{
					System.out.println(" Name of the element  is not available");
				}
			}
			else
			{
				 HiddenElementsCount++;
			}
				
		}
		System.out.println(" Visible  Elements Count "  +VisibleElementsCount);
		System.out.println(" Hidden Elements Count " +HiddenElementsCount);
			}
}
	        
	
		  
	//Collect all elements in page source and seggregate them as visible and hidden in a page.	
		  
  