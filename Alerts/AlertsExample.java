package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement alertProperty=driver.findElement(By.id("alert1"));
		alertProperty.click();
		Thread.sleep(5000);
//		Alert alertText=driver.switchTo().alert();
//		alertText.accept();
		//driver.switchTo().alert().accept();
		
		//driver.switchTo().alert().dismiss();
		
//		String obj=driver.switchTo().alert().getText();
//		System.out.println(obj);
		
		driver.switchTo().alert().sendKeys("LiveTech");
		

	}

}
