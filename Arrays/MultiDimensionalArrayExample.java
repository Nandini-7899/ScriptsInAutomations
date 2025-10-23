package com.Arrays;

public class MultiDimensionalArrayExample {

	public static void main(String[] args) {
		
		//datatype variablename[row][column]=new datatype[][];
		
		String array1[][]=new String[2][2];
		
		//0,1 --> 00,01,10,11
		//0,1,2 -->00,01,10,11,20,02,21,12,22
		//0,1,2,3 -->00,01,10,11,20,02,21,12,22,30,03,31,32,33,23,13
		
		array1[0][0]="Hyderabad";
		array1[0][1]="Ameerpet";
		array1[1][0]="LiveTech";
		array1[1][1]="Testing Tools";
		
		System.out.println(array1[0][0]);
		System.out.println(array1[0][1]);
		System.out.println(array1[1][0]);
		System.out.println(array1[1][1]);
		
		System.out.println("########################");
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.println(array1[i][j]);
			}
		}
System.out.println("########################");
		
		for(int i=0;i<=1;i++)
		{
			for(int j=0;j<=1;j++)
			{
				System.out.println(array1[i][j]);
			}
		}
		

	}

}
