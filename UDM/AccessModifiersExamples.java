package com.UDM;

public class AccessModifiersExamples {
	
	public void addition()
	{
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println("The value of c after addition is:"+c);
	}
	protected void substraction()
	{
		int a=10;
		int b=20;
		int c=a-b;
		System.out.println("The value of c after substraction is:"+c);
	}

	public static void main(String[] args) {
		AccessModifiersExamples a=new AccessModifiersExamples();
		a.addition();
		a.substraction();
		a.division();
		a.multiplication();
		
	}
	public void multiplication()
	{
		int a=10;
		int b=20;
		int c=a*b;
		System.out.println("The value of c after multiplication is:"+c);
	}
	void division()
	{
		int a=10;
		int b=20;
		int c=a/b;
		System.out.println("The value of c after division is:"+c);
	}

}
