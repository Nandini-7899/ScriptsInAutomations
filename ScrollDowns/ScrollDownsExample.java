package com.ScrollDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownsExample {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//using pixels
//		js.executeScript("window.scrollBy(0,300)", "");
//		Thread.sleep(3000);
//		js.executeScript("window.scrollBy(0,-300)", "");
		
		//visibility of the webelement
		
//	WebElement ContextMenu=driver.findElement(By.linkText("Context Menu"));
//	js.executeScript("arguments[0].scrollIntoView();", ContextMenu);
//	
	//bottom of the web page
	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	
	}

}
