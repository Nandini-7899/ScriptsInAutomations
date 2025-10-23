package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDropDownExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	driver.manage().window().maximize();
	WebElement course=driver.findElement(By.id("course"));
	Select courseName=new Select(course);
	
	List<WebElement>courseNameOptions=courseName.getOptions();
	
//	int sizeofSingleSelection=courseNameOptions.size();
//	System.out.println(sizeofSingleSelection);
	System.out.println(courseNameOptions.size());
	for(int i=0;i<courseNameOptions.size();i++)
	{
		System.out.println(courseNameOptions.get(i).getText());
	}
	
System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

for(WebElement options:courseNameOptions)
{
	System.out.println("The course name option is:"+options.getText());
}

courseName.selectByIndex(0);
Thread.sleep(5000);
courseName.selectByVisibleText("Dot Net");
Thread.sleep(5000);
courseName.selectByValue("js");

WebElement selected=courseName.getFirstSelectedOption();
System.out.println("The first selected option is:"+selected.getText());
	
List<WebElement>allOptions=courseName.getAllSelectedOptions();

for(WebElement options:allOptions)
{
	System.out.println("All selected options are:"+options.getText());
}
//courseName.deselectByIndex(0);
//courseName.deselectAll();
courseName.deselectByValue("js");
//courseName.deselectByVisibleText("Dot Net");
	}

}
