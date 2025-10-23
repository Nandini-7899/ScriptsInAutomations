package com.OOPSConcepts;

public class MethodOverloadingExample {
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	
	public void add(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	
	

	public static void main(String[] args) {
		MethodOverloadingExample obj=new MethodOverloadingExample();
		obj.add(10, 20);
		obj.add(30, 20, 10);

	}

}
