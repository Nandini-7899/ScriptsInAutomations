package com.OOPSConcepts;

public class E extends D{
	
	public void selWebDriver()
	{
		System.out.println("Selenium WebDriver");
		System.out.println(x+y);
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		E obj=new E();
		obj.sellIDE();
		obj.sellRC();
		obj.selWebDriver();
	}

}
