package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class sin_inverse extends themainclass
{
	void sin_1_30() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[@onClick=\"r('asin')\"])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='.' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb5=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	      wb5.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      	      
	}

	void sin_1_45() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[@onClick=\"r('asin')\"])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='.' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()='7' and @class='scinm'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb5=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	      wb5.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      	      
	}
	void sin_1_60() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb = driver.findElement(By.id("scirdsettingr"));
	      //clicking 
	      wb.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[@onClick=\"r('asin')\"])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='.' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

		  //searching the = text
		  WebElement wb5 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
		  wb5.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      

	      WebElement wb7=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb7.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      	      
	}
	
	void sin_1_90() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb = driver.findElement(By.id("scirdsettingr"));
	      //clicking 
	      wb.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[@onClick=\"r('asin')\"])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='1' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
	      WebElement wb4=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	      wb4.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      

	      WebElement wb5=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb5.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);      	      
	}
	
	
}
