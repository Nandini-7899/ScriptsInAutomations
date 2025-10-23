package com.ControlFlowStatements;

public class DecisionMakingStatementsExample {

	public static void main(String[] args) {
		
		int a=20;
		int b=10;
		int c=15;
		//if statement
//		if(a<b)
//		{
//			System.out.println("The value of a is grater than b");
//		}
		
		//if else statement
		
//		if(a<b)
//		{
//			System.out.println("true");
//		}
//		else
//		{
//			System.out.println("false");
//		}
		
		//if-else-if statement
		
//		if((a>b)&&(a>c))
//		{
//			System.out.println("The value of a is greater than b and c");
//		}
//		else
//			if(b>c)
//			{
//				System.out.println("The value of b is greater than a and c");
//			}
//			else
//			{
//				System.out.println("The value of c is greater than a and b");
//			}
		
		//nested if statements
		
//		if(a<b)
//		{
//			System.out.println("Manual");
//			if(b>c)
//			{
//				System.out.println("Automation");
//				System.out.println("Testing");
//			}
//			System.out.println("Java");
//		}
		
		//switch Statements
		
		int weekday=1;
		switch(weekday)
		{
		case 1:
			System.out.println("Monday");
		break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6: 
			System.out.println("saturday");
			break;
		case 7:
			System.out.println("sunday");
			break;
			default:
				System.out.println("The above is not matching any condition");
		
	}

}}
