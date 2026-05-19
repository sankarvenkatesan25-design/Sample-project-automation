package com.demo.practice;

public class Logicaloperator {

	public static void main(String[] args) {
		int age = 17;
        int marks = 70;

        if (age >= 18 && marks >= 50) 
        {
            System.out.println("Eligible for admission");
        }
        
        if (age < 18 || marks < 50) 
        {
            System.out.println("Not eligible for admission");
            
        }
    }


	}


