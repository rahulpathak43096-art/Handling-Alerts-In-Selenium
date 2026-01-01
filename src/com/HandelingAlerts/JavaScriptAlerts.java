//WA Selenium Java program and validate through TestNG
package com.HandelingAlerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class JavaScriptAlerts {

	WebDriver driver;
	int total = 0;

	@BeforeTest
	public void SetUP() {
		System.setProperty("webdriver.chrome.driver",
				"D:\\SeleniumCompletePrograms\\HandlingAlertsInSelenium\\ChromeDriverJars\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
	}
	@Test
	public void Alerts() throws InterruptedException {
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Alert  alert=driver.switchTo().alert();
		Thread.sleep(8000);
		alert.accept();
		String result = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result);
		Assert.assertEquals("You successfully clicked an alert", result);
		
		driver.findElement(By.xpath("(//button[normalize-space()='Click for JS Confirm'])[1]")).click();
		Alert alert2= driver.switchTo().alert();
		Thread.sleep(8000);
		alert2.dismiss();
		String result2 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result2);
		Assert.assertEquals("You clicked: Cancel", result2);
		
		driver.findElement(By.xpath("(//button[normalize-space()='Click for JS Confirm'])[1]")).click();
		Alert alert3= driver.switchTo().alert();
		Thread.sleep(8000);
		alert3.accept();
		String result3 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result3);
		Assert.assertEquals("You clicked: Ok", result3);
		
		driver.findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();
		driver.switchTo().alert().sendKeys("Anurag");
		alert.accept();
		Thread.sleep(8000);
		String result4 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result4);
		Assert.assertEquals("You entered: Anurag", result4);
		
//		driver.get("");
//		String result5 = driver.findElement(By.xpath("")).getText();
//		Thread.sleep(8000);
	}
	

	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
