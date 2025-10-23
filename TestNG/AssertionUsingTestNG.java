package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionUsingTestNG {
	
	int expected=5;
	int actual=2;
	@Test
	public void assertionTest()
	{
		//Assert.assertEquals(expected,actual, "Both are equal");
		//Assert.assertNotEquals(expected, actual, "Both are not equal");
		//Assert.assertTrue(expected<2, "Condition is true");
		//Assert.assertFalse(expected<2, "Condition is false");
		//Assert.assertNull(actual, "Object is null");
		Assert.assertNotNull(actual,"Object is not null");
	}

}
