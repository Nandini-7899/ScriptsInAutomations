package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.Log4j.Logs;

public class LocatorsExample {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		//id
		//Method 1
		//driver.findElement(By.id("email")).sendKeys("LiveTech");

		//Method 2
		//		WebElement userName=driver.findElement(By.id("email"));
		//		userName.sendKeys("Testing Tools");

		//Method 3
		//	String userNameTestData="Selenium";
		//	By userName=By.id("email");
		//	WebElement user=driver.findElement(userName);
		//	user.sendKeys(userNameTestData);

		//		WebElement password=driver.findElement(By.id("pass"));
		//		password.sendKeys("Livetech123@gmail.com");

		//name
		//		WebElement userName=driver.findElement(By.name("email"));
		//		userName.sendKeys("Institute");
		//		
		//		WebElement password=driver.findElement(By.name("pass"));
		//		password.sendKeys("Testing");
		//		
		//		WebElement login=driver.findElement(By.name("login"));
		//		login.click();

		//className
		//		WebElement userName=driver.findElement(By.className("inputtext"));
		//		userName.sendKeys("Live");
		//		
		//		WebElement password=driver.findElement(By.className("inputtext"));
		//		password.sendKeys("Tech");

		//linkText
		//	WebElement link=driver.findElement(By.linkText("Forgotten password?"));
		//	link.click();

		//driver.findElement(By.partialLinkText("?")).click();

		//TagName()

		//List<WebElement>links=driver.findElements(By.tagName("a"));

		//System.out.println(links.size());
		//Logs.info(links.size());
		//		int obj=links.size();
		//		System.out.println(obj);

		//Xpath

		//		WebElement email=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input"));
		//		email.sendKeys("Core");
		//		
		//		WebElement password=driver.findElement(By.xpath("//*[@id=\"pass\"]"));
		//		password.sendKeys("Java");

		//		WebElement email=driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']"));
		//		email.sendKeys("Tools in Java");

		//CSS selector
		//		WebElement css=driver.findElement(By.cssSelector("#email"));
		//		css.sendKeys("Automation");

		WebElement selector=driver.findElement(By.cssSelector("input[id='email']"));
		selector.sendKeys("Testing");
	}

}
