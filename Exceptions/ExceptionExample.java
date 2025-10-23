package com.Exceptions;

public class ExceptionExample {

	public static void main(String[] args) {
		
		int a=9;
		int b=0;
		int c=0;
		//c=a/b;
		try {
		c=a/b;
		}
		catch(ArithmeticException ae)
		{
			System.out.println(ae.toString());
		}
		System.out.println("program executed");
	
				


//finally {
//	
//	System.out.println("Program terminated");
//	System.out.println(c);
//
//}
	}

}
