package com.Constructors;

public class ExplictConstructorExample {
	
	public int i;

	public static void main(String[] args) {
		
		ExplictConstructorExample ic=new ExplictConstructorExample(30);
		//System.out.println(ic.i);
		
	}
	
//	public ExplictConstructorExample()
//	{
//		i=20;
//		System.out.println(i);
//	}

	public ExplictConstructorExample(int a)
	{
		i=a;
		System.out.println(i);
	}

}
