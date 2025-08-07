package com.evs.practice;

import java.awt.Window;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTabs {

	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.com/");
		ArrayList tabs = new ArrayList(driver.getWindowHandles());
		// switch on the flipkart
		driver.switchTo().window((String) tabs.get(0));
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Redmi");
//		driver.findElement(By.xpath("(//a[@title='Login'])[1]")).click();
		driver.findElement(By.xpath("//img[@alt='Grocery']")).click();

		// work on amazon
		driver.switchTo().window((String) tabs.get(1));
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		// dismiss alert
		driver.findElement(By.xpath("//input[@data-action-type='DISMISS']")).click();

	}

}
