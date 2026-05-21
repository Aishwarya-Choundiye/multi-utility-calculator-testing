package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class division_operation extends themainclass
{
	    void division() throws InterruptedException
	    {
	    	//waiting for 3 sec
	        Thread.sleep(3000);
	    	
	        //searching the 3rd text
	        WebElement wb1=driver.findElement(By.xpath("(//span[text()='3' and @class='scinm'])[1]"));
	        wb1.click();
	    	//waiting for 1 sec
	        Thread.sleep(3000);
	    
	    	//searching the 9th text
	        WebElement wb2=driver.findElement(By.xpath("(//span[text()='9' and @class='scinm'])[1]"));
	        wb2.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    	
	        //searching the 5th text
	        WebElement wb3=driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
	        wb3.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    	
	        //searching the 6th text
	        WebElement wb4=driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
	        wb4.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    	
	    	//searching the * text
	        WebElement wb5=driver.findElement(By.xpath("//span[@onclick=\"r('/')\"]"));
	        wb5.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    	
	    	//searching the 5th text
	        WebElement wb6=driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
	        wb6.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    		        
			//searching the = text
		    WebElement wb8 = driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
		    wb8.click();
			//waiting for 1 sec
	        Thread.sleep(1000);
	    
	        WebElement wb9=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	        wb9.click();
	    	//waiting for 1 sec
	        Thread.sleep(1000);
	    
	    }


}
