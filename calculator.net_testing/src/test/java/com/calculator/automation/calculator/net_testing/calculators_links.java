package com.calculator.automation.calculator.net_testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class calculators_links extends Set_up
{
@Test
	void cal_link() throws InterruptedException
	{
		//stop for 1 sec
		Thread.sleep(1000); 	
		List<WebElement> l1=driver.findElements(By.partialLinkText("Calculator"));
		System.out.println("Size of WebElement is :"+l1.size());
		
		for(int i=0;i<l1.size();i++)
		{
			System.out.println(l1.get(i));
			l1.get(i).click();
			//stop for 1 sec
			Thread.sleep(2000); 
			driver.navigate().back();
		}
	}
}
