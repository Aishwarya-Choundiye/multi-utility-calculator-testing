package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class signin extends themainclass
{
	void sign() throws InterruptedException
	{
		Thread.sleep(2);
		WebElement w1=driver.findElement(By.linkText("sign in"));
		w1.click();
	}
}
