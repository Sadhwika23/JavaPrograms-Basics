package com.basics;

import java.util.Scanner;

public class SwappingofTwoNumbers2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("first value: ");
		int a = sc.nextInt();

		System.out.println("second value: ");
		int b = sc.nextInt();

		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("first Value: " + a);
		System.out.println("Second Value: " + b);


	}

}
