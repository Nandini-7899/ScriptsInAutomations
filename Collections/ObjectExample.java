package com.Collections;

public class ObjectExample {

	public static void main(String[] args) {
		// Object array name [] =new Object[size]; 
		
		Object array1[]=new Object[4];
		
		array1[0]=34;
		array1[1]=98.9;
		array1[2]='I';
		array1[3]="Institute";
		
		for(int i=0;i<array1.length;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@");
		for(int i=0;i<4;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@");
		for(int i=0;i<=3;i++)
		{
			System.out.println(array1[i]);
		}
		
	}

}
