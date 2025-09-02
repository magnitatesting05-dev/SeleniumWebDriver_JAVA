package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test77 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.facebook.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5. To get the count of all elements by using findElemeents method
		List<WebElement> l= driver.findElements(By.xpath("//*"));
		System.out.println("Total Elements " +l.size());
		 int VisibleElementsCount=0;
		 int HiddenElementsCount=0;
		 int EnabledElementsCount=0;
		 int DisabledElementsCount=0;
		 
	        
		//6. go to each and every element
		for (WebElement e:l)
		{
	   //7. Check if the element is displayed or not.
			if(e.isDisplayed())
			{
				VisibleElementsCount++;
				//8. Check if the displayed element is enabled or disabled
				if(e.isEnabled())
				{
					EnabledElementsCount++;
					
				}
				else
				{
					DisabledElementsCount++;
				}
					
				}
			else
			{
				HiddenElementsCount++;
			}
		}
					System.out.println(" Visible  Elements Count "  +VisibleElementsCount);
					System.out.println(" Hidden Elements Count " +HiddenElementsCount);
					System.out.println(" Enabled  Elements Count "  +EnabledElementsCount);
					System.out.println(" Disabled  Elements Count "  +DisabledElementsCount);
	}}
					
		

	        
	
		  
	//collect all elements in page source and display visible, hidden,enabled and disabled.
		  
  