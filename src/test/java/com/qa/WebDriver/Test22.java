package com.qa.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test22 {

	public static void main(String[] args) throws Exception {
	
				
				// 1. Launch the Browser

				RemoteWebDriver driver= new ChromeDriver();
				
				// 2. Enter the url in the browser
				
			  driver.get("https://www.flipkart.com");
			  
			  		//3. wait for 5 seconds
			  
					    Thread.sleep(5000);
					   
					    
					    // 4.To get the title of the page
					    
					 String  x = driver.getTitle();
					 System.out.println(x);
			  		
				
				
				

			}

		}


	


