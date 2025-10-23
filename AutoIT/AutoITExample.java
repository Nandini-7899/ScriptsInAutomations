package com.AutoIT;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoITExample {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		
		WebElement username=driver.findElement(By.id("txtUsername"));
		username.sendKeys("JOSHI");
		
		WebElement password=driver.findElement(By.id("txtPassword"));
		password.sendKeys("Nandu@7899");
		
		WebElement login=driver.findElement(By.id("btnLogin"));
		login.click();
		
		WebElement pim=driver.findElement(By.id("menu_pim_viewPimModule"));
		pim.click();
		
		WebElement addEmploye=driver.findElement(By.id("menu_pim_addEmployee"));
		addEmploye.click();
		
		WebElement firstname=driver.findElement(By.id("firstName"));
		firstname.sendKeys("Lord");
		
		WebElement lastname=driver.findElement(By.id("lastName"));
		lastname.sendKeys("Balaji");
		
		WebElement photo=driver.findElement(By.id("photofile"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",photo);
		String autoItPath = System.getProperty("user.dir") + "\\BrowserDriverFiles\\FileUploadScript1.exe";
		System.out.println(autoItPath);
		Runtime.getRuntime().exec("\"" + autoItPath + "\"");
		Thread.sleep(5000);
		WebElement save=driver.findElement(By.id("btnSave"));
		save.click();
		Thread.sleep(5000);
		WebElement edit=driver.findElement(By.id("btnSave"));
		edit.click();
		Thread.sleep(5000);
		driver.findElement(By.id("empPic")).click();
	}

}

