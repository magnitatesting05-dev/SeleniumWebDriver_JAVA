package com.qa.sikulix;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.sikuli.script.Screen;

public class Test2 {

	public static void main(String[] args) throws Exception {
		//1. Launch the chrome browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://the-internet.herokuapp.com/basic_auth");

		//4. Wait 10 seconds
		Thread.sleep(10000);

		//5. enter username, password click on sign in
		Screen s= new Screen();
		s.type("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\images\\username.png", "admin");
		Thread.sleep(5000);
		s.type("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\images\\password.png", "admin");
		Thread.sleep(5000);
		s.click("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\images\\signin.png");
		Thread.sleep(5000);

		//6.close the browser
		driver.quit();
	}





}
