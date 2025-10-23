package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAsserionExample {
	
	@Test
	public void testHardAssertion()
	{
		System.out.println("Hard AssertionTest1 is Successfull");
		Assert.assertEquals("a","b","Both are equal");
		System.out.println("Hard Assertion Test2 is Successfull");
		
	}

}
