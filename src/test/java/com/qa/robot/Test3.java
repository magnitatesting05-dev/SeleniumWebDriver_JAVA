package com.qa.robot;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test3 {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the chrome browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		//4. Wait 10 seconds
		Thread.sleep(10000);
		
		//5. Enter the username
		StringSelection x= new StringSelection("admin");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(x, null);
		//ctrl+v
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(5000);
		
		
		//6. Press the Tab key in keyboard
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
		
		
		//7. Enter the password
		StringSelection y= new StringSelection("admin");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(y,null);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(5000);
				
		//8. Press the tab key in keyboard.
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		//9.Press the Enter key in keyboard.
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		

	}

}
