package com.demo.practice;

public class Removeanyletterfromstring {

	public static void main(String[] args) {
		String name = "sankar";
		
		String name1=new String("sasi");
		
		System.out.println(name.replace("a",""));	
		
		int a=10;
		int b=10;
		
		System.out.println(a==b);
		//System.out.println(a.equals(b));
		
		Integer x= a;
		Integer y= 12;
		System.out.println(x.equals(y));
		
		String name2 = "Sasi venkatesan";
		System.out.println(name2.charAt(12));
		System.out.println(name2.replace(" ",""));
		
		String name3= "green yellow";
		System.out.println(name3.indexOf('y'));
		
		String name4= "yzzabzzyzyz";
		System.out.println(name4.replace('z','g'));
		
		
		

	}

}
