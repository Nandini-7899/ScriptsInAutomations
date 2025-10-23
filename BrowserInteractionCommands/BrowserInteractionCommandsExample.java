package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExample {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		//get()
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//maximize()
		driver.manage().window().maximize();
		//getPageSource()
		String code= driver.getPageSource();
		System.out.println(code);
		//System.out.println(driver.getPageSource());
		//getTitle()

		String title=driver.getTitle();
		System.out.println("The title of the facebook application is:"+title);

		//getCurrentUrl()

		String url=driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(3000);
		//navigate().to()
		driver.navigate().to("https://www.amazon.in/");

		//navigate().back()
		Thread.sleep(3000);
		driver.navigate().back();

		//navigate().forward()

		Thread.sleep(3000); 
		driver.navigate().forward();

		//navigate().refresh() 
		Thread.sleep(3000); 
		driver.navigate().refresh();

		//close()
		// dri7ver.close();

		//quit()

		driver.quit();
	}

}
