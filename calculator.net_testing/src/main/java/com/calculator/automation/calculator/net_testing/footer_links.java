package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;

public class footer_links extends themainclass 
{
	void footer() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[text()='about us']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='sitemap']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='terms of use']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='privacy policy']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='calculator.net']")).click();
		Thread.sleep(2000);
	}
}
