package com.CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorExample {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//Tagname#idvalue
//		WebElement userName=driver.findElement(By.cssSelector("input#email"));
//		userName.sendKeys("LiveTech");
//		WebElement password=driver.findElement(By.cssSelector("input#pass"));
//		password.sendKeys("Institute");
		
		//Tagname.classname
		
//		WebElement user=driver.findElement(By.cssSelector("input.inputtext"));
//		user.sendKeys("Live");
		
		//Tagname[attribute=’value’] 
	WebElement username=	driver.findElement(By.cssSelector("input[placeholder='Email address or phone number']"));
	username.sendKeys("Testing Tools");
	//Tagname.class[attribute=’value] 
	
	WebElement password=driver.findElement(By.cssSelector("input.inputtext[id='pass']"));
	
	password.sendKeys("Tools");
	
	WebElement button=driver.findElement(By.cssSelector("Button._42ft[name='login']"));
	button.click();
	}

}
