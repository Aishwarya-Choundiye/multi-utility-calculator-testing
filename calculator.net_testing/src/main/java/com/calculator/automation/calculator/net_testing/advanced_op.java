package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class advanced_op extends themainclass
{
	void adv_op() throws InterruptedException
	{
		//pi value
		WebElement wb1=driver.findElement(By.xpath("//span[@class='scifunc' and text()='π']"));
		wb1.click();
		//waiting for 1 sec
	    Thread.sleep(1000);
		
	    //equal to
	    WebElement wb2=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb2.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);      

	    //clear
	    WebElement wb3=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb3.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    
	    //e ruler's value
	  	WebElement wb4=driver.findElement(By.xpath("//span[@class='scifunc' and text()='e']"));
	  	wb4.click();		
	  	//waiting for 1 sec
	  	Thread.sleep(1000);
	  	
	  	//equal to
	    WebElement wb5=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb5.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);      

	  	//clear
	    WebElement wb6=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb6.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	
	    WebElement wb7=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb7.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);      

	    
		//finding and clicking 10 with the power
	    WebElement wb8 = driver.findElement(By.xpath("(//span[@onClick=\"r('10x')\"])[1]"));
	    //clicking 
	    wb8.click();
		//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //finding the 3 and clicking 
		WebElement wb9 = driver.findElement(By.xpath("(//span[text()='3' and @class='scinm'])[1]"));
		wb9.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //equal to
	    WebElement wb10=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb10.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);      

	    //clear
	    WebElement wb11=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb11.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	
		//finding and clicking e-1 with the power
	    WebElement wb12 = driver.findElement(By.xpath("(//span[@onClick=\"r('ex')\"])[1]"));
	    //clicking 
	    wb12.click();
		//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //finding the 3 and clicking 
		WebElement wb13 = driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
		wb13.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //equal to 
	    WebElement wb14=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb14.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb15=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb15.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	

	    //finding the 3 and clicking 
		WebElement wb16 = driver.findElement(By.xpath("(//span[text()='9' and @class='scinm'])[1]"));
		wb16.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

		//finding and clicking e-1 with the power
	    WebElement wb17 = driver.findElement(By.xpath("(//span[@onClick=\"r('x2')\"])[1]"));
	    //clicking 
	    wb17.click();
		//waiting for 1 sec
	    Thread.sleep(1000);
	
	    //equal to 
	    WebElement wb18=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb18.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb19=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb19.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	


	    //finding the 3 and clicking 
		WebElement wb20 = driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
		wb20.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

		//finding and clicking e-1 with the power
	    WebElement wb21 = driver.findElement(By.xpath("(//span[@onClick=\"r('x3')\"])[1]"));
	    //clicking 
	    wb21.click();
		//waiting for 1 sec
	    Thread.sleep(1000);
	
	    //equal to 
	    WebElement wb22=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb22.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb23=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb23.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);

	    
	    //finding the 3 and clicking 
		WebElement wb24 = driver.findElement(By.xpath("(//span[text()='7' and @class='scinm'])[1]"));
		wb24.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb25 = driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
	  	wb25.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

		//finding and clicking e-1 with the power
	    WebElement wb26 = driver.findElement(By.xpath("(//span[@onClick=\"r('pow')\"])[1]"));
	    //clicking 
	    wb26.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb27 = driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
	  	wb27.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb = driver.findElement(By.xpath("(//span[text()='4' and @class='scinm'])[1]"));
	  	wb.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb28=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb28.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb29=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb29.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    

		//finding and clicking e-1 with the power
	    WebElement wb30 = driver.findElement(By.xpath("(//span[@onClick=\"r('log')\"])[1]"));
	    //clicking 
	    wb30.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

     	//finding the 3 and clicking 
	  	WebElement wb31 = driver.findElement(By.xpath("(//span[text()='1' and @class='scinm'])[1]"));
	  	wb31.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb32 = driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
	  	wb32.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb33 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
	  	wb33.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb34=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb34.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb35=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb35.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    
	    //finding and clicking e-1 with the power
	    WebElement wb36 = driver.findElement(By.xpath("(//span[@onClick=\"r('ln')\"])[1]"));
	    //clicking 
	    wb36.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb37 = driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
	  	wb37.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb38 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
	  	wb38.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb39=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb39.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb40=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb40.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    

	    //finding and clicking e-1 with the power
	    WebElement wb41 = driver.findElement(By.xpath("(//span[@onClick=\"r('sqrt')\"])[1]"));
	    //clicking 
	    wb41.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb42 = driver.findElement(By.xpath("(//span[text()='4' and @class='scinm'])[1]"));
	  	wb42.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb43 = driver.findElement(By.xpath("(//span[text()='9' and @class='scinm'])[1]"));
	  	wb43.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb44 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
	  	wb44.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb45=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb45.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb46=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb46.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    

	    //finding and clicking e-1 with the power
	    WebElement wb47 = driver.findElement(By.xpath("(//span[@onClick=\"r('3x')\"])[1]"));
	    //clicking 
	    wb47.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb48 = driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
	  	wb48.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb49 = driver.findElement(By.xpath("(//span[text()=')' and @class='scifunc'])[1]"));
	  	wb49.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb50=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb50.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb51=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb51.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);


	    //finding the 3 and clicking 
	  	WebElement wb52 = driver.findElement(By.xpath("(//span[text()='1' and @class='scinm'])[1]"));
	  	wb52.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);
	    
	    //finding the 3 and clicking 
	  	WebElement wb53 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
	  	wb53.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding and clicking e-1 with the power
	    WebElement wb54 = driver.findElement(By.xpath("(//span[@onClick=\"r('apow')\"])[1]"));
	    //clicking 
	    wb54.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb55 = driver.findElement(By.xpath("(//span[text()='2' and @class='scinm'])[1]"));
	  	wb55.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //equal to 
	    WebElement wb56=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb56.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb57=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb57.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);


	    //finding the 3 and clicking 
	  	WebElement wb58 = driver.findElement(By.xpath("(//span[text()='5' and @class='scinm'])[1]"));
	  	wb58.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding and clicking e-1 with the power
	    WebElement wb59 = driver.findElement(By.xpath("(//span[@onClick=\"r('n!')\"])[1]"));
	    //clicking 
	    wb59.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //equal to 
	    WebElement wb60=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb60.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb61=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb61.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);

	    
    	//finding the 3 and clicking 
	  	WebElement wb62 = driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
	  	wb62.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb63 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
	  	wb63.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb64 = driver.findElement(By.xpath("(//span[text()='0' and @class='scinm'])[1]"));
	  	wb64.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding and clicking e-1 with the power
	    WebElement wb65 = driver.findElement(By.xpath("(//span[@onClick=\"r('pc')\"])[1]"));
	    //clicking 
	    wb65.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //equal to 
	    WebElement wb66=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb66.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb67=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb67.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);


	    //finding the 3 and clicking 
	  	WebElement wb68 = driver.findElement(By.xpath("(//span[text()='6' and @class='scinm'])[1]"));
	  	wb68.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding the 3 and clicking 
	  	WebElement wb69 = driver.findElement(By.xpath("(//span[text()='8' and @class='scinm'])[1]"));
	  	wb69.click();
	  	//waiting for 1 sec
	  	Thread.sleep(1000);

	    //finding and clicking e-1 with the power
	    WebElement wb70 = driver.findElement(By.xpath("(//span[@onClick=\"r('1/x')\"])[1]"));
	    //clicking 
	    wb70.click();
		//waiting for 1 sec
	    Thread.sleep(1000);

	    //equal to 
	    WebElement wb71=driver.findElement(By.xpath("(//span[text()='=' and @class='scieq'])[1]"));
	    wb71.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);
	    
	    //clear
	    WebElement wb72=driver.findElement(By.xpath("(//span[text()='AC' and @class='scieq'])[1]"));
	    wb72.click();
	  	//waiting for 1 sec
	    Thread.sleep(1000);

	    
	}

}
