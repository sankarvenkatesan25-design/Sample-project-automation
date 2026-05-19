package com.demo.practice;

public class Stringclass {

	public static void main(String[] args) {
         String name="sankar";
		
		String name1=new String("sankar");
		
		String name2="sasi";
		
		String name3=" welcome";
		
		System.out.println(name.concat(name3));
		System.out.println(name.concat(" Welcome"));
		
		System.out.println(name.contains("an"));
		System.out.println(name.contains(name3));
		

	}

}
