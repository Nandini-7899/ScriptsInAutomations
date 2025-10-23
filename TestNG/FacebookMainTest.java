package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class FacebookMainTest extends FacebookBaseTest {
	@Test
	public void testing()
	{
		WebElement userName=driver.findElement(By.id("email"));
		userName.sendKeys("Livetech");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("LiveTech123@gmail.com");
		
		WebElement login=driver.findElement(By.name("login"));
		login.click();
	}
	

}
