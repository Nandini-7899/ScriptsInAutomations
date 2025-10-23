package com.KeyboardActions;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyPressExample {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/key_presses");
		driver.manage().window().maximize();
Actions action=new Actions(driver);
action.sendKeys(Keys.ENTER).perform();
Thread.sleep(3000);
action.sendKeys(Keys.TAB).perform();
Thread.sleep(3000);
action.sendKeys(Keys.BACK_SPACE).perform();
Thread.sleep(3000);
action.sendKeys(Keys.ADD).perform();
action.sendKeys(Keys.ARROW_DOWN).perform();

	}
	}


