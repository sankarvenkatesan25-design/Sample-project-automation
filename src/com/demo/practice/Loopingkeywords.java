package com.demo.practice;

public class Loopingkeywords {

	public static void main(Stringclass[] args) {
		for(int i=1;i<10;i++)
		{
			if(i==5)
			{
			   break;  
			}
			
			System.out.println(i);
		}
		
		System.out.println("*********************");
		
		for(int i=1;i<10;i++)
		{
			if(i==5)
			{
			   continue; 
			}
			System.out.println(i);
		}
		
	}

}


