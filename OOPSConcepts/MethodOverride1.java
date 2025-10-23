package com.OOPSConcepts;

public class MethodOverride1 {
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		MethodOverride1 m1=new MethodOverride1();
		m1.add(20, 30);
		MthodOverride m2=new MthodOverride();
	m2.add(80, 100);
				
	}

}
