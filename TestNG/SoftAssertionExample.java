package com.TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {

	
	@Test
	public void testSoftAssertion()
	{
		SoftAssert soft=new SoftAssert();
		System.out.println("Soft Assertion test is successfull");
		soft.assertEquals("a","b", "both are equal");
		System.out.println("Soft Assertion2 is successfull");
		soft.assertTrue(false, "Assertion is fail");
		System.out.println("Soft assertion test3 is successfull");
		
	}
}
