package com.qa.WebDriver;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test90 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.google.co.in");	  
		// 4. wait for 10 seconds
		Thread.sleep(10000);

		//5.To get all the elements in the page source
		List<WebElement> l= driver.findElements(By.xpath("//*"));
		System.out.println("Total no of elements :"+l.size());
		int WorkingLink=0;
		int BrokenLink=0;
		//6. Goto each element
		for(WebElement e:l)
		{
			//7.search for each href attribute
			if(e.getAttribute("href")!=null)
			{
				//8.check href attribute value starts with https or http
				String x = e.getAttribute("href");
				if (x.startsWith("https")|x.startsWith("http"))
				{
					System.out.println("href Attribute value start with http or https");

					//9. connect to API Server to get the status code
					URL u = new URL(x);
					HttpURLConnection con=(HttpURLConnection) u.openConnection();
					if(con.getResponseCode()==200)
					{
						System.out.println(" Working Link");
						WorkingLink++;
					}

					else
					{
						System.out.println(" Broken Link");
						BrokenLink++;
					}
				}
				else
				{
					System.out.println("href Attribute value will not start with http or https");
				}  
			}
		}
		System.out.println("Working Link Count : "  +WorkingLink);
		System.out.println("Broken Link Count : "  +BrokenLink);



	}}

//collect all the working links and broken links in the page.	











