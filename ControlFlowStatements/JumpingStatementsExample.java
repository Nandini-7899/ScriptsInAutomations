package com.ControlFlowStatements;

public class JumpingStatementsExample {

	public static void main(String[] args) {
		
//		for(int i=1;i<=5;i++)
//		{
//			if(i==3)
//			{
//				break;
//			}
//			else
//			{
//				System.out.println(i);
//				
//			}
//		}
		
//		for(int i=1;i<=5;i++)
//		{
//			if(i==3)
//			{
//				continue;
//			}
//			else
//			{
//				System.out.println(i);
//				
//			}
//		}
		
		int sum=add(10,20);
		System.out.println(sum);
	}
	
	public static int add(int a, int b)
	{
		int sum=(a+b);
		return sum;
		
	}

}
