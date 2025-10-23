package com.VisibilityOfAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		WebElement userName=driver.findElement(By.id("username"));
		boolean displayed=userName.isDisplayed();
		System.out.println(displayed);
		userName.sendKeys("Livetech");
		
		WebElement password=driver.findElement(By.id("password"));
		boolean enabled=password.isEnabled();
		System.out.println(enabled);
		password.sendKeys("Livetech123@gmail.com");
		
		WebElement remember=driver.findElement(By.id("rememberUn"));
		boolean selected=remember.isSelected();
		System.out.println(selected);
		Thread.sleep(3000);
		remember.click();
		boolean selected1=remember.isSelected();
		System.out.println(selected1);
	
	}

}
