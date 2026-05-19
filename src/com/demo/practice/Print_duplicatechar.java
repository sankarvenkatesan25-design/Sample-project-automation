package com.demo.practice;

public class Print_duplicatechar {

	public static void main(String[] args) {
		String s= "sankar";
		
		for(int i=0;i<s.length();i++)
		{
			for(int j=i+1;j<s.length();j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					System.out.println(s.charAt(i));
					
				}
					
			}
		}
		

	}

}

