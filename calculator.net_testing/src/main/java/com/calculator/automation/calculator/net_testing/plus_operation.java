package com.calculator.automation.calculator.net_testing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class plus_operation extends themainclass
{
		void launch()
		{
			//initializing the chromedriver
			driver=new ChromeDriver();
			
			//maximizing the window
			driver.manage().window().maximize();
			
			//opening the site 
			driver.get("https://www.calculator.net/");
			
			//waiting for elements visibility 
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		}
		
		void plus() throws InterruptedException
		{
			//searching the 4th text
		    WebElement wb1 = driver.findElement(By.xpath("(//span[text()='4' and @class='scinm'])[1]"));
		    //clicking 
		    wb1.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    	
		    //searching the + text
		    WebElement wb2 = driver.findElement(By.xpath("(//span[text()='+' and @class='sciop'])[1]"));
		    wb2.click();
			//waiting for 1 sec
	        Thread.sleep(1000);
	    
			//searching the 6th text
		    WebElement wb3 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
		    wb3.click();
			//waiting for 1 sec
	        Thread.sleep(1000);
	    
			//searching the = text
		    WebElement wb4 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		    wb4.click();
			//waiting for 1 sec
	        Thread.sleep(1000);
	    
	        WebElement wb5=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	        wb5.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    
		}	
}

