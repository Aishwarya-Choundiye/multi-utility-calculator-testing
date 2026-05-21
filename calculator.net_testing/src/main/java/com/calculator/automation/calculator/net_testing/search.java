package com.calculator.automation.calculator.net_testing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class search extends themainclass
{
	void searchbutton() throws InterruptedException
	{
		Thread.sleep(2);
		WebElement w=driver.findElement(By.id("calcSearchTerm"));
		w.sendKeys("Finance");
	}
}
