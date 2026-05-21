package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class sin_op extends themainclass
{
	void sin_0() throws InterruptedException
	{
	  //searching the 4th text
      WebElement wb1 = driver.findElement(By.xpath("(//span[text()='sin' and @class='scifunc'])[1]"));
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
	  WebElement wb3 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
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

	void sin_30() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[text()='sin' and @class='scifunc'])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='3' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb5 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		  wb5.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);
	}
	void sin_45() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[text()='sin' and @class='scifunc'])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='4' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb5 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		  wb5.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);	  
	}
	
	void sin_60() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[text()='sin' and @class='scifunc'])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb5 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		  wb5.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);	  
	}
	void sin_90() throws InterruptedException
	{
		  //searching the 4th text
	      WebElement wb1 = driver.findElement(By.xpath("(//span[text()='sin' and @class='scifunc'])[1]"));
	      //clicking 
	      wb1.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
		
	      //searching the = text
		  WebElement wb2 = driver.findElement(By.xpath("(//span[text()='9' and @class='scinm'])[1]"));
		  wb2.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb3 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
		  wb3.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      //searching the = text
		  WebElement wb4 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
		  wb4.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);
	  
		  //searching the = text
		  WebElement wb5 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		  wb5.click();
		  //waiting for 1 sec
	      Thread.sleep(1000);

	      WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	      wb6.click();
	  	  //waiting for 1 sec
	      Thread.sleep(1000);	  
	}
}



