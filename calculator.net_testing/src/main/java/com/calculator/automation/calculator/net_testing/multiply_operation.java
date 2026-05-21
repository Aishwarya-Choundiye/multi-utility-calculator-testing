package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class multiply_operation extends themainclass 
{
    void multiply_op() throws InterruptedException
    {
    	//waiting for 3 sec
        Thread.sleep(3000);
    	
        //searching the 2nd text
        WebElement wb1=driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
        wb1.click();
    	//waiting for 1 sec
        Thread.sleep(3000);
    
    	//searching the 7th text
        WebElement wb2=driver.findElement(By.xpath("(//span[text()='7' and @class='scinm'])[1]"));
        wb2.click();
    	//waiting for 1 sec
        Thread.sleep(1000);
    	
        //searching the 0th text
        WebElement wb3=driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
        wb3.click();
    	//waiting for 1 sec
        Thread.sleep(1000);
    	
    	//searching the * text
        WebElement wb4=driver.findElement(By.xpath("//span[@onclick=\"r('*')\"]"));
        wb4.click();
    	//waiting for 1 sec
        Thread.sleep(1000);
    	
    	//searching the 5th text
        WebElement wb5=driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
        wb5.click();
    	//waiting for 1 sec
        Thread.sleep(1000);
    	
    	//searching the 8th text
        WebElement wb6=driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
        wb6.click();
        //waiting for 1 sec
        Thread.sleep(1000);
        
    	//searching the 1 text
        WebElement wb7=driver.findElement(By.xpath("(//span[text()='1' and @class='scinm'])[1]"));
        wb7.click();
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
