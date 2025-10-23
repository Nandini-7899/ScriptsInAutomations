package com.StringComparision;

import java.util.Arrays;

public class StringExample {

	public static void main(String[] args) {
		
		String s1="LiveTech";
		System.out.println(s1);
		
		String s2="Livetech123@gmail.com";
		System.out.println(s2);
		System.out.println(s1+" "+s2);
		
		String s3="Hello";
		String s4=new String("Hello World");
		String s5="Hello";
		String s6=new String("Hello World");
		
		//== Address will verify
		//equals - text/data will verify
		System.out.println(s3==s5);//True
		System.out.println(s3==s4);//false
		System.out.println(s3==s6);//false
		System.out.println(s5==s6);//false
		System.out.println(s4==s6);//false
		
		//equals()
		System.out.println(s3.equals(s5));//true
		System.out.println(s3.equals(s4));//false
		System.out.println(s3.equals(s6));//false
		System.out.println(s5.equals(s6));//false
		System.out.println(s4.equals(s6));//true
		
		//equalsIgnorecase()
		String s7="Hello World";
		String s8="HELLO WORLD";
		System.out.println(s7.equals(s8));
		System.out.println(s7.equalsIgnoreCase(s8));
		
		//contains()
		System.out.println(s7.contains("W"));
		System.out.println(s8.contains("q"));
		System.out.println(s8.contains("D"));
		System.out.println(s8.contains("d"));
		
		//startsWith()
		System.out.println(s7.startsWith("H"));
		System.out.println(s7.startsWith("I"));
		System.out.println(s7.startsWith("E"));
		
		//endsWith()
		System.out.println(s8.endsWith("D"));
		System.out.println(s8.endsWith("E"));
		System.out.println(s1.endsWith("H"));
		
		//length
		System.out.println(s1.length());
		System.out.println(s2.length());
		System.out.println(s7.length());
		
		//trim()
		String s9="  Hello World   ";
		System.out.println(s9.length());
		System.out.println(s9.trim());
		System.out.println(s9.trim().length());
		
		//indexOf()
		System.out.println(s9.indexOf("l"));//4
		System.out.println(s9.lastIndexOf("l"));//11
		System.out.println(s9.indexOf("o"));//6
		System.out.println(s9.lastIndexOf("o"));//9
		
		//toLowercase()
		System.out.println(s8.toLowerCase());
		System.out.println(s1.toLowerCase());
		System.out.println(s7.toLowerCase());
		//toUppercase()
		System.out.println(s8.toUpperCase());
		System.out.println(s1.toUpperCase());
		System.out.println(s7.toUpperCase());
		
		//charAt()
		System.out.println(s8.charAt(6));
		System.out.println(s9.charAt(9));
		System.out.println(s2.charAt(20));
		System.out.println(s1.charAt(1));
		
		//subString()
		
		System.out.println(s7.substring(2));
		System.out.println(s2.substring(3));
		System.out.println(s7.substring(1, 6));
		System.out.println(s8.substring(0, 5));
		
		//split()
		
		String s10="Th@is i@s m@y cl@ass";
		System.out.println(s10.split("\\@"));
		System.out.println(Arrays.toString(s10.split("\\@")));
		
		//replace()
		System.out.println(s10.replace("@", "$"));
		System.out.println(s10.replace("s", "n"));
		
		//replaceAll()
		System.out.println(s10.replaceAll("Th@is i@s m@y cl@ass", "My Class"));
	}
	

}
