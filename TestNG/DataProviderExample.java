package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {
	
	@DataProvider(name="loginData")
	public Object[][] getdata(){
		return new Object[][] {
		
			{"Joshi","Laddu"},
			{"Laddu","Nandu@7899"},
			{"Laddu","Jamoon"},
			{"JOSHI","Nandu@7899"}
		
	};
	}
	@Test(dataProvider="loginData")
	public void LoginData(String username, String password)
	{
		System.out.println("Username:"+username+" "+"Password:"+password);
	ChromeDriver driver=new ChromeDriver();
	driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
	driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
	
	WebElement userName=driver.findElement(By.id("txtUsername"));
	userName.sendKeys(username);
	
	WebElement passWord=driver.findElement(By.id("txtPassword"));
	passWord.sendKeys(password);
	
	WebElement login=driver.findElement(By.id("btnLogin"));
	login.click();
	
	WebElement welcome=driver.findElement(By.id("welcome"));
	welcome.click();
	
	WebElement logout=driver.findElement(By.linkText("Logout"));
	logout.click();
	
	
	}

}
