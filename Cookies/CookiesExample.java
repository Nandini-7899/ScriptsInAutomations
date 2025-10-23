package com.Cookies;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesExample {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/shop/men");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		
		Set<Cookie>cookies=driver.manage().getCookies();
		
//		int CookieSize=cookies.size();
//		System.out.println(CookieSize);
		
		System.out.println(cookies.size());
		
		for(Cookie cookie:cookies)
		{
			System.out.println(cookie.getName()+"  "+cookie.getValue());
		}

		System.out.println(driver.manage().getCookieNamed("vw"));
		
		
		Cookie obj=new Cookie("MyCookie","123556666");
		driver.manage().addCookie(obj);
		cookies=driver.manage().getCookies();
		System.out.println(cookies.size());
		
		for(Cookie cookie1:cookies)
		{
			System.out.println(cookie1.getName()+"  "+cookie1.getValue());
		}
		
		driver.manage().deleteCookie(obj);
		
		cookies=driver.manage().getCookies();
		System.out.println(cookies.size());
		
		for(Cookie cookie2:cookies)
		{
			System.out.println(cookie2.getName()+"  "+cookie2.getValue());
		}
		driver.manage().deleteAllCookies();
		cookies=driver.manage().getCookies();
		System.out.println(cookies.size());
		
		
	}

}
