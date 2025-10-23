package com.MultipleWindows;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabs {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
	
		driver.get("https://www.myntra.com/shop/men");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.meesho.com/");
		
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.myntra.com/shop/men");
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.selenium.dev/");
	Thread.sleep(4000);
	//driver.close();
	driver.quit();
	}

}
