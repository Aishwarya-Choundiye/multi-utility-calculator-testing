package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class footer extends Set_up {
	
	@Test
	void footer_links() throws InterruptedException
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
