package com.Datatypes;

public class IntegerExample {
	static int intvariable;

	public static void main(String[] args) {
	
		System.out.println("The default value of intvariable is:"+intvariable);
		intvariable=90;
		System.out.println("The actual value of intvariable is:"+intvariable);
		
		System.out.println("Size is "+Integer.SIZE/8+" Byte");
		System.out.println("The minimum value of int variable is:"+Integer.MIN_VALUE);
	System.out.println("The maximum value of int variable is:"+Integer.MAX_VALUE);
	}

}
