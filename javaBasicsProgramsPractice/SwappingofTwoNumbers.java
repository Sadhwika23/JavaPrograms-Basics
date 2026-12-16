package com.basics;

import java.util.Scanner;

//1. Write a Java program to swap two numbers using a temporary variable.
//Read two numbers from the user and display the values before and after swapping.
public class SwappingofTwoNumbers {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("first value: ");
		int a = sc.nextInt();

		System.out.println("second value: ");
		int b = sc.nextInt();

		int temp = b;
		b = a;
		a = temp;
		
		
		System.out.println("first Value: " + a);
		System.out.println("Second Value: " + b);
	}

}
