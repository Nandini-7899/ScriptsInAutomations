package com.OOPSConcepts;

public class Person {
	
	String name="LiveTech";
	int age=30;
	
	public void talk()
	{
		System.out.println("My name is:"+name);
		System.out.println("My age is:"+age);
	}
	
public static void main(String[] args) {
	Person p=new Person();
	p.talk();
}
}
