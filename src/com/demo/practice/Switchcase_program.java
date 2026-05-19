package com.demo.practice;

public class Switchcase_program {

	public static void main(String[] args) {
		int mark=50;
		
		switch(mark)
		{
		case 50: System.out.println("D grade");
		break;
		case 60: System.out.println("C grade");
		case 70: System.out.println("B grade");
		case 80: System.out.println("A grade");
		
		}
		
		System.out.println("------------------------------");
		
		String name= "sankar";
		String name1= "venkatesan";
		System.out.println(name.concat(name1));
		System.out.println(name.contains("an"));
		System.out.println(name.contains("we"));

		
	}

}
