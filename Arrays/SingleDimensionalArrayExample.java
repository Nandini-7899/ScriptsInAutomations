package com.Arrays;

public class SingleDimensionalArrayExample {

	public static void main(String[] args) {
		
		//datatype variablename[]=new datatype[size];
		
		int array1[]=new int[4];
		array1[0]=20;
		array1[1]=60;
		array1[2]=50;
		array1[3]=30;
		array1[4]=10;
		System.out.println(array1[0]);
		System.out.println(array1[1]);
		System.out.println(array1[2]);
		System.out.println(array1[3]);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@");
		for(int i=0;i<4;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@");
		for(int i=0;i<=3;i++)
		{
			System.out.println(array1[i]);
		}
		
	}

}
