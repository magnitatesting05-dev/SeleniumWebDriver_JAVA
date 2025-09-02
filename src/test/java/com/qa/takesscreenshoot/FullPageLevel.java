package com.qa.takesscreenshoot;

import java.io.File;

import javax.imageio.ImageIO;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import ru.yandex.qatools.ashot.shooting.ShootingStrategy;

public class FullPageLevel {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3.Enter the url
		driver.get("https://shop.polymer-project.org/");
		
		//4. wait 10 sec
		Thread.sleep(10000);
		
		//5.Take the screenshot of Fullpage
		AShot as= new AShot();
		ShootingStrategy  shs= ShootingStrategies.viewportPasting(3000); //scrolldown the page for every 3 seconds
		Screenshot src= as.shootingStrategy(shs).takeScreenshot(driver);// take the screenshot of the page.
		File dest=new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\FullPageLevelScreenshot.png");
		
		//copy the file from source to destination
		ImageIO.write(src.getImage(), "PNG", dest); // write the image to file
	}

}