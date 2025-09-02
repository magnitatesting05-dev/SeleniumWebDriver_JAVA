package com.qa.robot;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test4 {

	public static void main(String[] args) throws Exception {
		//1. Launch the chrome Browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_input_type_file");
		
		//4. wait 10 sec
		Thread.sleep(10000);
		
		//5.Click on choose file button.(choose file button is under frame,so switch to frame)
		driver.switchTo().frame("iframeResult");
		WebElement e=driver.findElement(By.xpath("(//input[@id='myfile'])[1]"));
		Actions act=new Actions(driver);
		act.moveToElement(e).moveByOffset(-10, 0).build().perform();
		act.click(e).build().perform();
		Thread.sleep(10000);					
		//6.Select a file from the  file dialog using Robot class.
		//copy the file path into the clipboard
		StringSelection x= new StringSelection("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\PageLvelScreenshot.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(x, null);
		//press ctrl+v to paste the file path
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);	
		
		//8. Wait 10 seconds
		Thread.sleep(10000);
		
		//7.click on open button.(press Enter key in keyboard)
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		

	}

}
