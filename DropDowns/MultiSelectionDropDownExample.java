package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropDownExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	driver.manage().window().maximize();
	WebElement ide=driver.findElement(By.id("ide"));
	Select ideName=new Select(ide);
	
	List<WebElement>ideNameOptions=ideName.getOptions();
	
//	int sizeofSingleSelection=courseNameOptions.size();
//	System.out.println(sizeofSingleSelection);
	System.out.println(ideNameOptions.size());
	for(int i=0;i<ideNameOptions.size();i++)
	{
		System.out.println(ideNameOptions.get(i).getText());
	}
	
System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

for(WebElement options:ideNameOptions)
{
	System.out.println("The course name option is:"+options.getText());
}

ideName.selectByIndex(0);
Thread.sleep(5000);
ideName.selectByVisibleText("IntelliJ IDEA");
Thread.sleep(5000);
ideName.selectByValue("nb");

WebElement selected=ideName.getFirstSelectedOption();
System.out.println("The first selected option is:"+selected.getText());
	
List<WebElement>allOptions=ideName.getAllSelectedOptions();

for(WebElement options:allOptions)
{
	System.out.println("All selected options are:"+options.getText());
}
//courseName.deselectByIndex(0);
Thread.sleep(5000);
ideName.deselectAll();
Thread.sleep(5000);
//ideName.deselectByValue("nb");
//courseName.deselectByVisibleText("Dot Net");
	}

}
