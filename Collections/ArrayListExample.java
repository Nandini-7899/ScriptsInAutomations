package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		
		//List<datatype> arrayListname =new Array List<> (); 
		
		List<Object>arrayList1=new ArrayList<>();
		
		arrayList1.add(20);
		arrayList1.add(56.8);
		arrayList1.add('L');
		arrayList1.add("LiveTech");
		
		for(int i=0;i<arrayList1.size();i++)//0<3,1<3,2<3,3<4,4<4
		{
			System.out.println(arrayList1.get(i));
		}
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<4;i++)
		{
			System.out.println(arrayList1.get(i));
		}
System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(Object index:arrayList1)
		{
			System.out.println(index);
		}

	}

}
