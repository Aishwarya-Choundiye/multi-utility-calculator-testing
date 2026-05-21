package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class search_and_signin extends Set_up
{
@BeforeClass
	void searchbutton() throws InterruptedException
	{
		Thread.sleep(2);
		WebElement w=driver.findElement(By.id("calcSearchTerm"));
		w.sendKeys("Finance");
	}

@AfterClass
void sign() throws InterruptedException
{
	Thread.sleep(2);
	WebElement w1=driver.findElement(By.linkText("sign in"));
	w1.click();
}

}
