package com.demo.practice;

public class Nestedif_ifelseclass {

	public static void main(String[] args) {
		        int marks = 80;

		        if (marks >= 50) {                        // Outer if
		            System.out.println("passed");

		            if (marks >= 75) {                    // Nested if
		                System.out.println("Grade A");
		            } else {                              // Nested else
		                System.out.println("Grade B");
		            }

		        } else {                                  // Outer else
		            System.out.println("fail");
		        }
		    }
		}

