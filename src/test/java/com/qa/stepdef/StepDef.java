package com.qa.stepdef;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	public RemoteWebDriver driver;
	
	@Given("the Chrome browser is launched")
	public void chromeBrowserLaunched() {
		 driver=new ChromeDriver();
	   
	}

	@Given("the browser window is maximized")
	public void browserWindowMaximized() {
		driver.manage().window().maximize();
	    
	}

	@Given("the user navigates to {string}")
	public void  Launchurl(String url) {
		driver.get(url);
	   
	}

	@Then("wait for {int} seconds")
	public void wait(Integer waitingTime) throws Exception {
		Thread.sleep(Duration.ofSeconds(waitingTime));
	     
	}

	@Then("the user enters {string} in the search bar and presses the Enter key")
	public void searchWithWords(String word) {
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys(word,Keys.ENTER);
	    
	}

	@Then("verify that the page title contains {string}")
	public void titleContains(String expectedTitle) {
		//Actual title we get from the application
		//expected title is passed from the feature file
		String actualTitle= driver.getTitle();
		if(actualTitle.contains(expectedTitle))
		{
			System.out.println("Title contains expected value");
		}
		else
		{
			System.out.println("Title does not contains expected value");
		}
		
	}
	
	@Then("the user enters <word> in the search bar and presses the Enter key and verify the page title should contains the same word or not")
	public void checkingTitleWordsForMultipleWords(DataTable dt) throws Exception {
		  List<String> l = dt.asList();
		   for(int i=1;i<l.size();i++)
		   {
			   driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys(l.get(i),Keys.ENTER);
			          String actualTitle = driver.getTitle();
			          if(actualTitle.contains(l.get(i)))
			          {
			        	 System.out.println("Title contains expected value") ;
			          }
			          else
			          {
			        	  System.out.println("Title does not contains expected value");   
			          }
			          Thread.sleep(5000);
			          driver.navigate().back();
			          
		   }
		  
	}
	
	@Given("I navigate to  the url {string}")
	public void launchURL(String url) {
		driver.get(url);
		
	}
	    

	@Given("enter the username as {string} as username in username text field.")
	public void enterUsername(String username) throws Exception {
		driver.findElement(By.xpath("// input[@type='email']")).sendKeys(username);
		Thread.sleep(5000);
		
	    
	}

	@Then("click on Next.")
	public void clickOnNext() throws Exception {
     driver.findElement(By.xpath("//span[text()='Next']")).click();
     Thread.sleep(5000);
	}
		
	     
	

	@Then("enter the password as {string} as password in password text field.")
	public void enterPassword(String password)throws Exception {
		driver.findElement(By.xpath("//input[@name='Passwd']")).sendKeys(password);
		Thread.sleep(5000);
	    
	}
	
	@Then("click on Next button.")
	public void clickOnNextButton() throws Exception {
     driver.findElement(By.xpath("//span[text()='Next']")).click();
     Thread.sleep(5000);
	}		    
	
	@When("click on compose and Enter To, subject, Message body and click on send button")
	public void clickOnComposeAndSendMail(DataTable dt) throws Exception {
		              List <Map<String,String>> l= dt.asMaps();
		              for(int i=0;i<l.size();i++)
		              {
		driver.findElement(By.xpath("//div[text()='Compose']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("// input[@aria-label='To recipients']")).sendKeys(l.get(i).get("To"));
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@aria-label='Subject']")).sendKeys(l.get(i).get("subject"));
		Thread.sleep(5000);
		driver.findElement(By.xpath("// div[@aria-label='Message Body']")).sendKeys(l.get(i).get("Message body"));
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Send']")).click();
		Thread.sleep(5000);
		              }
	       
	}

	@Then("click on profileicon")
	public void clickOnProfileIcon() throws Exception{
		driver.findElement(By.xpath("//a[contains(@aria-label,'Google Account: ')]")).click();
		Thread.sleep(5000);
		//17. switch into inside frame and click on sign out button
		driver.switchTo().frame("account");
	}				
	
	@Then("click on signout")
	public void clickOnSignout() throws Exception {
		driver.findElement(By.xpath("//div [text()='Sign out']")).click();
		Thread.sleep(5000);
		driver.close();
	    
	}
	
	@Then("search with {string} and click on enter key")
	public void searchWithMultipleWords(String word) throws Exception{
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys(word);
		Thread.sleep(5000);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);//Press enter key
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(5000);
	    
	}

	@Then("page title contains {string}")
	public void pageTitle(String word) throws Exception{
		       String actualTitle  = driver.getTitle();
		       if (actualTitle.contains(word))
		    		   {
		    	   System.out.println("Actual Title contains expected value");
		    	   
		    		   }
		       else
		       {
		    	   System.out.println("Actual Title does not contains expected value");
		    	   
		       }
		       Thread.sleep(5000);
	    
	}

	@Then("quit the site")
	public void quit_the_site() {
		driver.close();
	    
	}
}



	    



	


