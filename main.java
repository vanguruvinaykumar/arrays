package com.codegnan.arrays;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		
		/*String[] fruits= {"banana", "guava","apple","kiwi"};
		for(int i=0;i<fruits.length;i++) {
			System.out.println(fruits[i]);
		}
		System.out.println("printing elements using enhanced for loop");
		for(String fruit:fruits) {
			System.out.println(fruit);
		}*/
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of an array");
		int size=sc.nextInt();
		int[] numbers=new int[5];
		System.out.println("enter elements to pass to the array : ");
		for(int i=0;i<size;i++) {
			numbers[i]=sc.nextInt();
			
		}
		System.out.println("in enhanced way");
		for(int n:numbers) {
			System.out.println(n);
		}
		

	}

}
