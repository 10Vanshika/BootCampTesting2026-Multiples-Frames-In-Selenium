package com.Coforge.MultipleFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.HelperClass;

public class MultipleFrameDemoTest {
public WebDriver driver;
	
	
	@Test
	public void LaunchTestAutomation() {
		driver = HelperClass.startBrowser("Chrome");
		
		driver.navigate().to("file:///C:/Multiple%20Frames/Iframes.html");
		
		int FramesNumber = driver.findElements(By.tagName("iframe")).size();
		System.out.print("Number of frames : " + FramesNumber);
		
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("8307974015");
		driver.findElement(By.id("log_password")).sendKeys("guptavanshika220@");
        driver.findElement(By.xpath("//input[@name='log_submit']")).click();

    	driver.navigate().to("file:///C:/Multiple%20Frames/Iframes.html");
    	driver.findElement(By.xpath("/html/body/a")).click();
    	
    	driver.navigate().to("https://www.selenium.dev/");
   driver.findElement(By.xpath("//*[@id = \"main_navbar\"]/ul/li[3]/a/span")).click();
	driver.navigate().to("file:///C:/Multiple%20Frames/Iframes.html");
	
	driver.switchTo().frame("Swag Labs");
 	driver.navigate().to("https://www.saucedemo.com/");
 	driver.findElement(By.xpath("/html/body")).click();
 	driver.findElement(By.id("user-name")).sendKeys("standard-user");
 	driver.findElement(By.name("password")).sendKeys("password@123");
 	driver.findElement(By.xpath("//input[@id='login-button']")).click();

		driver.quit();
}
}