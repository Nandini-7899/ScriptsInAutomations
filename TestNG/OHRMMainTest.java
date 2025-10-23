package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMainTest extends OHRMBaseTest {
	@Test
	public void LoginTest()
	{
		
		WebElement userName=driver.findElement(By.id("txtUsername"));
		userName.sendKeys("JOSHI");
		
		WebElement password=driver.findElement(By.id("txtPassword"));
		password.sendKeys("Nandu@7899");
		
		WebElement login=driver.findElement(By.id("btnLogin"));
		login.click();
		
		WebElement welcome=driver.findElement(By.id("welcome"));
		welcome.click();
		
		WebElement logout=driver.findElement(By.linkText("Logout"));
		logout.click();
		
	}

}
