package com.ClassObjectMethodExample;

public class Student {
	int sid;
	String sname;
	String sCourse;
	int sfee;
	
	public  void methodName1()
	{
		
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(sCourse);
		System.out.println(sfee);
	}
	
	public static void main(String[] args) {
		
		Student s=new Student();
		s.sid=101;
		s.sname="Nandini";
		s.sCourse="Testing Tools";
		s.sfee=5000;
		s.methodName1();
		s.methodName1();
		Student s1=new Student();
		s1.sid=200;
		s1.sname="Nandini Reddy";
		s1.sCourse="Full Testing Tools";
		s1.sfee=10000;
		s1.methodName2();
		s.methodName1();
		s1.methodName2();
	}
	
	public void methodName2()
	{
		
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(sCourse);
		System.out.println(sfee);
	}
	

}
