package com.Datatypes;

public class ShortExample {
	static short shortvariable;

	public static void main(String[] args) {
	
		System.out.println("The default value of shortvariable is:"+shortvariable);
		shortvariable=90;
		System.out.println("The actual value of shortvariable is:"+shortvariable);
		
		System.out.println("Size is "+Short.SIZE/8+" Byte");
		System.out.println("The minimum value of short variable is:"+Short.MIN_VALUE);
	System.out.println("The maximum value of short variable is:"+Short.MAX_VALUE);
	}

}
