package com.Datatypes;

public class ByteExample {
	static Byte bytevariable;

	public static void main(String[] args) {
	
		System.out.println("The default value of byte variable is:"+bytevariable);
		bytevariable=40;
		System.out.println("The actual value of byte variable is:"+bytevariable);
		
		System.out.println("Size is "+Byte.SIZE/8+" Byte");
		System.out.println("The minimum value of byte variable is:"+Byte.MIN_VALUE);
	System.out.println("The maximum value of byte variable is:"+Byte.MAX_VALUE);
	}

}
