package com.calculator.automation.calculator.net_testing;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Set_up 
{
	static ChromeDriver driver;
	
	@BeforeSuite
	void launching_Website()
	{
		//initializing the chrome driver
		driver=new ChromeDriver();
		
		//maximizing the window
		driver.manage().window().maximize();
		
		//opening the site 
		driver.get("https://www.calculator.net/");
		
		//waiting for elements visibility 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
    
	@Test
	void status_of_website()
	{
		System.out.println("Calculator WebSite Opened!!");
	}
	
	@AfterSuite
    void close_browser()
    {
	   driver.quit();
	   System.out.println("Suite Completed!");
    }
	
}
