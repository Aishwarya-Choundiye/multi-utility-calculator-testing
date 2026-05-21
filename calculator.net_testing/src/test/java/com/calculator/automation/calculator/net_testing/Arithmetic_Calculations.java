package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Arithmetic_Calculations extends Set_up
{
	
@Test(priority=2)
void minus_op() throws InterruptedException
{
	//waiting for 3 sec
    Thread.sleep(2000);
	//searching the 4th text
    WebElement wb1=driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
    wb1.click();
    
	//searching the 8th text
    WebElement wb2=driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
    wb2.click();
	//waiting for 1 sec
    Thread.sleep(1000);
    
	//searching the - text
    WebElement wb3=driver.findElement(By.xpath("//span[@onclick=\"r('-')\"]"));
    wb3.click();
	//waiting for 1 sec
    Thread.sleep(1000);

	//searching the 3rd text
    WebElement wb4=driver.findElement(By.xpath("(//span[text()='7' and @class='scinm'])[1]"));
    wb4.click();
	//waiting for 1 sec
    Thread.sleep(1000);
    
	//searching the 6th text
    WebElement wb5=driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
    wb5.click();
	//waiting for 1 sec
    Thread.sleep(1000);
    
	//searching the = text
    WebElement wb6=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
    wb6.click();
	//waiting for 1 sec
    Thread.sleep(1000);

    WebElement wb7=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
    wb7.click();
	//waiting for 1 sec
    Thread.sleep(1000);

}
	
@Test(priority=1)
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
    
@Test(priority=3)
void multiply_op() throws InterruptedException
{
	//waiting for 3 sec
    Thread.sleep(2000);
	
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

@Test(priority=4)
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
